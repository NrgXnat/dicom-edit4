/*
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;

import org.nrg.dcm.edit.AbstractAction;

/**
 * Null operation
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public class NoOp extends AbstractOperation {
    private final static String id = "NoOp";
    public NoOp(final int tag) { super(tag); }

    public Action makeAction(DicomObject o) throws AttributeException {
	return new AbstractAction(getTag()) {
	    public void apply() {}
	    public String toString() { return id; }
	};
    }

    public String apply(Map vals) {
	return (String)vals.get(new Integer(getTag()));
    }

    /*
     * all NoOp objects are equivalent
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) { return o instanceof NoOp; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() { return 41; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() { return id; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return id; }
}
