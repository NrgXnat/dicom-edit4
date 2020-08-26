/*
 * DicomBrowser: org.nrg.dcm.edit.NoOp
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * Null operation
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class NoOp extends AbstractOperation {
    private static final String id = "NoOp";

    public NoOp() { super(id); }

    public Action makeAction(DicomObject o) throws AttributeException {
        return new Action() {
            public void apply() {}
            public String toString() { return id; }
            public Integer getRow() {
                return null;
            }
            public void setRow(int newRow) {
            }
            public Integer getDifference() {
                return null;
            }
        };
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#affects(int)
     */
    public boolean affects(final int _) { return false; }
    
    public String apply(Map<Integer,String> vals) {
        return null;
    }

    /*
     * all NoOp objects are equivalent
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) { return o instanceof NoOp; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getTopTag()
     */
    public int getTopTag() { return 0; }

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
}
