/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.Map;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public class Assignment extends AbstractOperation {
    private final Value value;

    public Assignment(final int tag, final Value value) {
	super("Assign", tag);
	this.value = value;
    }
    
    public Assignment(final Integer tag, final Value value) {
	this(tag.intValue(), value);
    }
    
    public Assignment(final int tag, final String svalue) {
	this(tag, new ConstantValue(svalue));
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) {
	if (o instanceof Assignment) {
	    final Assignment oa = (Assignment)o;
	    return getTag() == oa.getTag() && value.equals(oa.value);
	} else {
	    return false;
	}
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
	return this.getTag() + value.hashCode();
    }

    public Action makeAction(final DicomObject o) throws AttributeException {
	return new AbstractAction(getTag()) {
	    public void apply() {
		try {
		    o.putString(new int[]{getTag()}, o.vrOf(getTag()), value.on(o));
		} catch (ScriptEvaluationException e) {
		    throw new RuntimeException(e);	// TODO: apply() should throw?
		}
	    }
	    
	    public String toString() {
		return MessageFormat.format("{0}: {1} := {2}",
			new Object[]{getName(), TagUtils.toString(getTag()), value});
	    }
	};
    }

    public String apply(final Map vals) throws ScriptEvaluationException {
	return value.on(vals);
    }


    public String toString() {
	final StringBuffer sb = new StringBuffer(getName());
	sb.append(" ");
	sb.append(TagUtils.toString(getTag()));
	sb.append(" := ").append(value);
	return sb.toString();
    }
}
