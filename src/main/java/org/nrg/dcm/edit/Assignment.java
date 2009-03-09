/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.List;
import java.util.Map;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public class Assignment extends AbstractOperation {
    private final String format;
    private final Integer[] tags;

    public Assignment(int tag, Object value) { this(tag, value.toString(), null); }

    public Assignment(final int tag, final String format, final List tags) {
	super(tag);
	this.format = format;
	if (null == tags) {
	    this.tags = null;
	} else {
	    final Object[] otags = (Object[])tags.toArray();
	    this.tags = new Integer[otags.length];
	    for (int i = 0; i < otags.length; i++) {
		this.tags[i] = (Integer)otags[i];
	    }
	}
    }

    public Assignment(final int ltag, final int rtag) {
	super(ltag);
	this.format = "{0}";
	this.tags = new Integer[]{new Integer(rtag)};
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) {
	if (o instanceof Assignment) {
	    Assignment oa = (Assignment) o;
	    if (format == null && oa.format != null) return false;
	    if (getTag() != oa.getTag()) return false;
	    return (format == oa.format) || format.equals(oa.format);
	} else return false;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
	int accum = 17;
	if (null != format) accum = accum * 37 + format.hashCode();
	if (null != tags) accum = accum * 37 + integerArrayHashCode(tags);
	return accum;
    }

    public Action makeAction(final DicomObject o) throws AttributeException {
	final String value;
	if (tags == null || tags.length == 0) {
	    value = format;
	} else {
	    final Object[] args = new String[tags.length];
	    for (int i = 0; i < tags.length; i++) {
		args[i] = DicomUtils.getString(o, tags[i].intValue());
	    }
	    value = MessageFormat.format(format, args);
	}

	return new AbstractAction(getTag()) {
	    public void apply() {
		o.putString(new int[]{getTag()}, o.vrOf(getTag()), value);
	    }
	    public String toString() {
		return MessageFormat.format("{0}: {1} := {2}",
			new String[]{getName(), TagUtils.toString(getTag()), value});
	    }
	};
    }

    public String apply(final Map vals) {
	if (tags == null || tags.length == 0) return format;
	final Object[] args = new String[tags.length];
	for (int i = 0; i < tags.length; i++) {
	    args[i] = vals.get(tags[i]);
	}
	return MessageFormat.format(format, args);
    }


    public String toString() {
	final StringBuffer sb = new StringBuffer(getName());
	sb.append(" ");
	sb.append(TagUtils.toString(getTag()));
	sb.append(" := \"");
	sb.append(format);
	sb.append("\"");
	if (tags != null) {
	    sb.append(" using");
	    for (int i = 0; i < tags.length; i++) {
		sb.append(" ");
		sb.append(TagUtils.toString(tags[i].intValue()));
	    }
	}
	return sb.toString();
    }

    public String getName() { return "Assign"; }

    private int integerArrayHashCode(Integer[] a) {
	int result = 17;
	for (int i = 0; i < a.length; i++) {
	    result = result * 37 + a[i].intValue();
	}
	return result;
    }
}
