/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.dcm4che2.data.DicomObject;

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

	private interface ValueGeneratorApplicator {
		String getNewValueFrom(ValueGenerator g) throws ScriptEvaluationException;
	}
	
	private String getValue(final String label, final int tag, final String old, final ValueGeneratorApplicator ga)
	throws ScriptEvaluationException {
		if (!generators.containsKey(label)) {
			throw new ScriptEvaluationException("undefined generator " + label);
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
			final String newv = ga.getNewValueFrom((ValueGenerator)generators.get(label));
			valueMap.put(old, newv);
			return newv;
		} else {
			return v;
		}
	}
	
	public String getValue(final String label, final int tag, final DicomObject o, final String old, final List values)
	throws ScriptEvaluationException {
		return getValue(label, tag, old, new ValueGeneratorApplicator() {
			public String getNewValueFrom(final ValueGenerator g) throws ScriptEvaluationException {
				return g.valueFor(o, old, values);
			}
		});
	}
	
	public String getValue(final String label, final int tag, final Map m, final String old, final List values)
	throws ScriptEvaluationException {
		return getValue(label, tag, old, new ValueGeneratorApplicator() {
			public String getNewValueFrom(final ValueGenerator g) throws ScriptEvaluationException {
				return g.valueFor(m, old, values);
			}
		});
	}
}