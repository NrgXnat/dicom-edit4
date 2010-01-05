/**
 * Copyright (c) 2010 Washington University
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
public final class IntegerValue implements Value {
	private final String sval;
	private final int val;
	
	public IntegerValue(final String value) {
		sval = value;
		val = Integer.parseInt(value);
	}
	
	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#getTags()
	 */
	public Set getTags() { return Collections.emptySet(); }

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#getVariables()
	 */
	public Set getVariables() { return Collections.emptySet(); }

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
	 */
	public String on(final DicomObject o) {
		return sval;
	}

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#on(java.util.Map)
	 */
	public String on(final Map m) {
		return sval;
	}

	public int getValue() { return val; }
}
