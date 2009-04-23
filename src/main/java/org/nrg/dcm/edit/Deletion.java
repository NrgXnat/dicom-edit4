/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class Deletion extends AbstractOperation {
    public Deletion(final int tag) { super("Delete", tag); }
    
    public Deletion(final Integer tag) { this(tag.intValue()); }

    public Action makeAction(final DicomObject o) throws AttributeException {
	return new AbstractAction(getTag()) {
	    public void apply() { o.remove(getTag()); }
	    public String toString() {
		return getName() + " " + TagUtils.toString(getTag());
	    }
	};
    }

    public String apply(Map vals) { return null; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
	return getName() + TagUtils.toString(getTag());
    }
}
