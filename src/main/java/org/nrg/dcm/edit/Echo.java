/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public final class Echo implements Operation {
    private final static int MAX_VALUE_LEN = 64;
    private final static String LINE_SEPARATOR = System.getProperty("line.separator");
    private final String format;
    private final Integer[] tags;

    public Echo(final String format, final List tags) {
	this.format = format;
	this.tags = (tags == null) ? null : (Integer[])tags.toArray();
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
     */
    public Action makeAction(final DicomObject o) {
	final String message;
	if (format == null) {
	    final List tagSet = new ArrayList();
	    if (tags == null) {
		for (Iterator ei = o.datasetIterator(); ei.hasNext(); ) {
		    final DicomElement de = (DicomElement)ei.next();
		    tagSet.add(new Integer(de.tag()));
		}
	    } else {
		tagSet.addAll(Arrays.asList(tags));
	    }

	    final StringBuffer sb = new StringBuffer();
	    for (final Iterator ti = tagSet.iterator(); ti.hasNext(); ) {
		final int tag = ((Integer)ti.next()).intValue();
		sb.append(TagUtils.toString(tag));
		sb.append(" ");
		try {
		    final String val = DicomUtils.getString(o, tag);
		    if (val != null && val.length() > MAX_VALUE_LEN) {
			sb.append(val.substring(0, MAX_VALUE_LEN));
			sb.append("...");
		    } else
			sb.append(val);
		} catch (AttributeVRMismatchException e) {
		    sb.append("[ ");
		    sb.append(TagUtils.toString(tag));
		    sb.append(" can not be displayed : ");
		    sb.append(e.getMessage());
		    sb.append(" ]");
		}
		sb.append(LINE_SEPARATOR);
	    }
	    message = sb.toString();
	} else {
	    final int nargs = tags == null ? 0 : tags.length;
	    final Object[] args = new String[nargs];
	    for (int i = 0; i < nargs; i++) try {
		args[i] = DicomUtils.getString(o, tags[i].intValue());
	    } catch (AttributeVRMismatchException e) {
		args[i] = MessageFormat.format("[ {0} cannot be displayed: {1} ]",
			new String[]{TagUtils.toString(tags[i].intValue()), e.getMessage()});
	    }
	    message = MessageFormat.format(format, args);
	}

	return new AbstractAction((tags != null && tags.length > 0) ? tags[0].intValue() : -1) {
	    public void apply() { System.out.print(message); }
	    public String toString() { return getName() + ": " + message; }
	};
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
     */
    public String apply(final Map vals) { return null; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getTag()
     */
    public int getTag() { return -1; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
	final StringBuffer sb = new StringBuffer(getName());
	if (format != null) {
	    sb.append("\"");
	    sb.append(format);
	    sb.append("\"");
	}
	if (tags != null) {
	    sb.append(" using");
	    for (int i = 0; i < tags.length; i++) {
		sb.append(" ");
		sb.append(TagUtils.toString(tags[i].intValue()));
	    }
	}
	return sb.toString();
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return "Echo"; }
}
