/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public final class Echo implements Operation {
    private final Value v;

    public Echo(final String message) {
	this(new ConstantValue(message));
    }
    
    public Echo(final Value v) {
	this.v = v;
    }
    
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

	return new AbstractAction(0) {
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
    public String toString() { return v.toString(); }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return "Echo"; }
}
