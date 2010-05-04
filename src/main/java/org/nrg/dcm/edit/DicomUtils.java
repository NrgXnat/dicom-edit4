/**
 * Copyright (c) 2009-2010 Washington University
 */
package org.nrg.dcm.edit;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.data.UID;
import org.dcm4che2.data.VR;
import org.dcm4che2.io.DicomInputStream;
import org.dcm4che2.io.StopTagInputHandler;
import org.slf4j.LoggerFactory;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class DicomUtils {
    private DicomUtils() {}	// prevent instantiation

    public static StringBuffer join(final StringBuffer sb, final Collection iterable, final String separator) {
	final Iterator i = iterable.iterator();
	if (i.hasNext()) {
	    sb.append(i.next());
	    while (i.hasNext()) {
		sb.append(separator);
		sb.append(i.next());
	    }
	}
	return sb;
    }

    public static String join(final Collection iterable, final String separator) {
	return join(new StringBuffer(), iterable, separator).toString();
    }

    public static StringBuffer join(final StringBuffer sb, final int[] array, final String separator) {
	if (array.length > 0) {
	    sb.append(array[0]);
	    for (int i = 1; i < array.length; i++) {
		sb.append(separator);
		sb.append(array[i]);
	    }
	}
	return sb;
    }

    public static String join(final int[] array, final String separator) {
	return join(new StringBuffer(), array, separator).toString();
    }

    public static StringBuffer join(final StringBuffer sb, final Object[] array, final String separator) {
	if (array.length > 0) {
	    sb.append(array[0]);
	    for (int i = 1; i < array.length; i++) {
		sb.append(separator);
		sb.append(array[i]);
	    }
	}
	return sb;
    }

    public static String join(final Object[] array, final String separator) {
	return join(new StringBuffer(), array, separator).toString();
    }


    private static interface Converter {
	String convert(DicomObject o, DicomElement e) throws AttributeVRMismatchException;
    }

    private final static Map conversions = new HashMap();
    static {
	conversions.put(VR.SQ, new Converter() {
	    public String convert(final DicomObject o, final DicomElement e)
	    throws AttributeVRMismatchException {
		throw new AttributeVRMismatchException(e.tag(), e.vr());
	    }
	});

	conversions.put(VR.UN, new Converter() {
	    public String convert(final DicomObject o, final DicomElement e) {
		return e.getString(o.getSpecificCharacterSet(), false);
	    }
	});

	conversions.put(VR.AT, new Converter() {
	    public String convert(final DicomObject o, final DicomElement e) {
		return join(e.getInts(false), "\\");
	    }
	});

	conversions.put(VR.OB, new Converter() {
	    public String convert(final DicomObject o, final DicomElement e) {
		return VR.OB.toString(e.getBytes(), o.bigEndian(), o.getSpecificCharacterSet());
	    }
	});
    }


    public static String getString(final DicomObject o, final int tag)
    throws AttributeVRMismatchException {
	final DicomElement de = o.get(tag);
	if (null == de) return null;
	final Converter converter = (Converter)conversions.get(de.vr());
	if (null == converter) {
	    // all other data types can be treated as simple strings, maybe with
	    // multiple values separated by backslashes.  Join these.
	    try {
		return join(de.getStrings(o.getSpecificCharacterSet(), false), "\\");
	    } catch (UnsupportedOperationException e) {
		throw new AttributeVRMismatchException(tag, de.vr());
	    }
	} else {
	    return converter.convert(o, de);
	}
    }


    private final static Pattern VALID_UID_PATTERN = Pattern.compile("(0|([1-9][0-9]*))(\\.(0|([1-9][0-9]*)))*");
    private final static int UID_MIN_LEN = 1;
    private final static int UID_MAX_LEN = 64;

    public static boolean isValidUID(final String uid) {
	if (null == uid) return false;
	final int len = uid.length();
	if (len < UID_MIN_LEN || UID_MAX_LEN < len) return false;
	return VALID_UID_PATTERN.matcher(uid).matches();
    }

    public static class DicomObjectException extends Exception {
	private final static long serialVersionUID = 1L;

	private DicomObjectException(final File f, final String message) {
	    super(buildMessage(f, message));
	}

	private DicomObjectException(final File f, final String message, final Throwable t) {
	    super(buildMessage(f, message), t);
	}

	private DicomObjectException(final File f, final Throwable t) {
	    this(f, null, t);
	}

	private DicomObjectException(final String message) {
	    super(message);
	}

	private DicomObjectException(final Throwable t) {
	    super(t);
	}

	private static final String buildMessage(final File f, final String message) {
	    final StringBuffer sb = new StringBuffer(f.getPath());
	    if (null != message) {
		sb.append(": ").append(message);
	    }
	    return sb.toString();
	}
    }



    /**
     * Returns the Transfer Syntax UID of the given DICOM object.
     * @param o DICOM object
     * @return Transfer Syntax UID
     */
    public static final String getTransferSyntaxUID(final DicomObject o) {
	final String ts = o.getString(Tag.TransferSyntaxUID);
	// Default TS is Implicit VR LE (PS 3.5, Section 10)
	return null == ts ? UID.ImplicitVRLittleEndian : ts;
    }


    /**
     * Reads a new DicomObject from the given InputStream
     * @param in InputStream from which the object will be read
     * @return new DicomObject
     * @throws DicomObjectException if the content is not a valid DICOM object
     * @throws IOException
     */
    public static DicomObject read(final InputStream in)
    throws DicomObjectException,IOException {
	return read(in, -1);
    }

    
    /**
     * Reads a new DicomObject from the given InputStream
     * @param in InputStream from which the object will be read
     * @param maxTag last DICOM attribute to be included in the object
     * @return new DicomObject
     * @throws DicomObjectException if the content is not a valid DICOM object
     * @throws IOException
     */
    public static DicomObject read(final InputStream in, final int maxTag)
    throws DicomObjectException,IOException {
	final BufferedInputStream bin = new BufferedInputStream(in);
	try {
	    final DicomInputStream din = new DicomInputStream(bin);
	    try {
		if (maxTag > 0) {
		    din.setHandler(new StopTagInputHandler(maxTag+1));
		}
		final DicomObject o = din.readDicomObject();
		if (o.contains(Tag.SOPClassUID)) {
		    return o;
		} else {
		    throw new DicomObjectException("no SOP class UID");
		}
	    } catch (IOException e) {
		throw e;
	    } catch (DicomObjectException e) {
		throw e;
	    } catch (Throwable e) {
		throw new DicomObjectException(e);
	    } finally {
		din.close();
	    }
	} finally {
	    bin.close();
	}
    }

    
    /**
     * Reads the named file into a new DicomObject
     * @param file File to be read
     * @return new DicomObject
     * @throws DicomObjectException if the content is not a valid DICOM object
     * @throws IOException
     */
    public static DicomObject read(final File file) throws DicomObjectException, IOException {
	return read(file, -1);
    }


    /**
     * Reads the named file into a new DicomObject
     * @param file File to be read
     * @param maxTag last tag to be included in the object
     * @return new DicomObject 
     * @throws DicomObjectException if the content is not a valid DICOM object
     * @throws IOException
     */
    public static DicomObject read(final File file, final int maxTag)
    throws DicomObjectException,IOException {
	InputStream fin = new FileInputStream(file);
	try {
	    if (file.getName().endsWith(".gz")) {
		fin = new GZIPInputStream(fin);
	    }
	    LoggerFactory.getLogger(DicomUtils.class).trace("reading " + file);
	    return read(fin, maxTag);
	} catch (IOException e) {
	    throw e;
	} catch (DicomObjectException e) {
	    throw new DicomObjectException(file, e.getMessage(), e.getCause());
	} finally {
	    fin.close();
	}
    }
    
    public static DicomObject read(final URI uri, final int maxTag)
    throws DicomObjectException,IOException,MalformedURLException {
	if ("file".equals(uri.getScheme())) {
	    return read(new File(uri), maxTag);
	} else if (uri.isAbsolute()){
	    final URL url = uri.toURL();
	    final InputStream in = url.openStream();
	    try {
		return read(in, maxTag);
	    } finally {
		in.close();
	    }
	} else {
	    throw new IllegalArgumentException("URIs must be absolute");
	}
    }
    
    public static DicomObject read(final URI uri)
    throws DicomObjectException,IOException,MalformedURLException {
	return read(uri, -1);
    }


    /**
     * Returns a new Date object that represents a date/time combination from the named
     * DA and TM attributes of the given DicomObject.  Assumes, but does not verify,
     * that attributes are of VR DA and TM, respectively.
     * @param o DicomObject from which dae/time should be extracted
     * @param dateTag DA attribute
     * @param timeTag TM attribute
     * @return combined Date object
     */
    public static Date getDateTime(final DicomObject o, final int dateTag, final int timeTag) {
	final Date date = o.getDate(dateTag);
	final Date time = o.getDate(timeTag);
	if (null == date) return time;
	if (null == time) return date;
	return new Date(date.getTime() + time.getTime());
    }
}
