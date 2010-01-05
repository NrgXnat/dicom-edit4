/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
class ValueEqualsConstraint extends AbstractValueConstraint implements ConstraintMatch {
	ValueEqualsConstraint(final int tag, final Value toMatch) {
		super(tag, toMatch);
	}
	
	ValueEqualsConstraint(final Integer tag, final Value toMatch) {
		this(tag.intValue(), toMatch);
	}

	protected boolean matches(final String pattern, final String value) {
		return value.equals(pattern);
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		return toString("equals");
	}
}
