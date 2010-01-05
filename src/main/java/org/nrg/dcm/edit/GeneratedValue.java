/**
 * Copyright (c) 2009 Washington University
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
public class GeneratedValue implements Value {
	private final GeneratorScope scope;
	private final int tag;
	private final String label;
	
	public GeneratedValue(final GeneratorScope scope, final int tag, final String label) {
		this.scope = scope;
		this.tag = tag;
		this.label = label;
	}
	
	
	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#getTags()
	 */
	public Set getTags() { return Collections.singleton(new Integer(tag)); }

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#getVariables()
	 */
	public Set getVariables() { return Collections.emptySet(); }

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
	 */
	public String on(final DicomObject o) throws ScriptEvaluationException {
		return scope.getValue(label, tag, o.getString(tag));
	}

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#on(java.util.Map)
	 */
	public String on(final Map m) {
		return scope.getValue(label, tag, (String)m.get(new Integer(tag)));
	}
}
