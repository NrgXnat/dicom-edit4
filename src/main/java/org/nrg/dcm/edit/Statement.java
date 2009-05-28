/*
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;

import org.dcm4che2.data.DicomObject;

public class Statement {
    private final Constraint c;
    private final Operation op;

    Statement(final Operation a) {
	this(null, a);
    }

    public Statement(final Constraint c, final Operation a) {
	this.op = a;
	this.c = c;
    }

    public boolean isConstrained() { return null != c; }
    
    public boolean matchesConstraint(final File f, final DicomObject o) {
	return null == c || c.matches(f, o);
    }
    
    public Operation getOperation() { return op; }
    
    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
	final StringBuffer sb = new StringBuffer(super.toString());
	if (c != null) {
	    sb.append(c).append(" => ");
	}
	sb.append(op);    
	return sb.toString();
    }
}
