/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.VR;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
final class DicomUtils {
    private DicomUtils() {}	// prevent instantiation

    public static StringBuffer join(final StringBuffer sb, final Iterable iterable, final String separator) {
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
    
    public static String join(final Iterable iterable, final String separator) {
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
	public String convert(DicomObject o, DicomElement e) throws AttributeVRMismatchException;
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

}
