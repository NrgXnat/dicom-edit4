/*
 * DicomBrowser: org.nrg.dcm.edit.Echo
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public final class Echo implements Operation {
    private final Value v;

    public Echo(final String message) {
        this(new ConstantValue(message));
    }

    public Echo(final Value v) {
        this.v = v;
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#affects(int)
     */
    public boolean affects(final int _) { return false; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
     */
    public Action makeAction(final DicomObject o) {
        String m;
        try {
            m = v.on(o);
        } catch (ScriptEvaluationException e) {
            m = "[uninterpretable: " + v + "]";
        }
        final String message = m;
        return new Action() {
            public void apply() { System.out.print(message); }
            public String toString() { return getName() + ": " + message; }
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
     * @see org.nrg.dcm.edit.Operation#getTopTag()
     */
    public int getTopTag() {
        final SortedSet<Integer> tags = v.getTags();
        return tags.isEmpty() ? 0 : tags.last();
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
     */
    public String apply(final Map<Integer,String> vals) {
        String m;
        try {
            m = v.on(vals);
        } catch (ScriptEvaluationException e) {
            m = "[uninterpretable: " + v + "]";
        }
        System.out.print(m);
        return null;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() { return v.toString(); }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return "Echo"; }
    
    public Operation clone() throws CloneNotSupportedException{return (Operation) super.clone();};
}
