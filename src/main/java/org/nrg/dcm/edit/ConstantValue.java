/**
 * Copyright (c) 2009,2010 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class ConstantValue implements Value {
    private final String value;
    
    public ConstantValue(final String value) {
	this.value = value;
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public Set getTags() { return Collections.EMPTY_SET; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set getVariables() { return Collections.EMPTY_SET; }
    
    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o) {
	return value;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map m) {
	return value;
    }
    
    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
    	final StringBuffer sb = new StringBuffer(super.toString());
    	sb.append(" (").append(value).append(")");
    	return sb.toString();
    }
}
