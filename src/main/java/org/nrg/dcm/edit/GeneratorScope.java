/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.Map;

import org.nrg.dcm.edit.GeneratedAssignment.NoGeneratorDefined;

/**
 * 
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class GeneratorScope {
	private final Map generators = new HashMap();
	private final Map maps = new HashMap();

	public void setGenerator(final String label, final ValueGenerator generator) {
		if (generators.containsKey(label)) {
			throw new IllegalArgumentException("redefining generator for label " + label);
		}
		generators.put(label, generator);
		maps.put(label, new HashMap());
	}

	public String getValue(final String label, final int tag, final String old) {
		if (!generators.containsKey(label)) {
			throw new NoGeneratorDefined(label);
		}
		assert maps.containsKey(label);
		final Map attrMap = (Map)maps.get(label);

		final Integer tagi = new Integer(tag);

		if (!attrMap.containsKey(tagi)) {
			attrMap.put(tagi, new HashMap());
		}
		final Map valueMap = (Map)attrMap.get(tagi);
		final String v = (String)valueMap.get(old);
		if (null == v) {
			final String newv = ((ValueGenerator)generators.get(label)).valueFor(old);
			valueMap.put(old, newv);
			return newv;
		} else {
			return v;
		}
	}
}