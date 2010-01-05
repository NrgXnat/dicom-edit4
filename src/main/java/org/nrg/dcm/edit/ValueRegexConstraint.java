/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
final class ValueRegexConstraint extends AbstractValueConstraint {
	public ValueRegexConstraint(final int tag, final Value toMatch) {
		super(tag, toMatch);
	}

	public ValueRegexConstraint(final Integer tag, final Value toMatch) {
		this(tag.intValue(), toMatch);
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.ValueConstraintMatch#matches(java.lang.String, java.lang.String)
	 */
	protected boolean matches(final String pattern, final String value) {
		return value.matches(pattern);
	}
	
	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		return toString("matches");
	}
}
