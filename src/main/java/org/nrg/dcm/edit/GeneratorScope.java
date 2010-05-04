/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * 
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class GeneratorScope {
	private final Logger logger = LoggerFactory.getLogger(GeneratorScope.class);
	private final Map maps = new HashMap();

	private interface GeneratorCache {
		String getValue(final int tag, final List params, final String old) throws ScriptEvaluationException;
	}
	
	private static final class TagCache implements GeneratorCache {
		private final Map attrs = new HashMap();
		private final ValueGenerator generator;
		
		TagCache(final ValueGenerator generator) {
			this.generator = generator;
		}
	
		public String getValue(final int tag, final List params, final String old)
		throws ScriptEvaluationException {
			final Integer key = new Integer(tag);
			if (!attrs.containsKey(key)) {
				attrs.put(key, new HashMap());
			}
			final Map valueMap = (Map)attrs.get(key);
			final String v = (String)valueMap.get(old);
			if (null == v) {
				final String newv = generator.valueFor(old, params);
				valueMap.put(old, newv);
				return newv;
			} else {
				return v;
			}
		}
	}
	
	public void setGenerator(final String label, final ValueGenerator generator) {
		maps.put(label, new TagCache(generator));
	}

	/**
	 * 
	 * @param label
	 * @param tag
	 * @param o
	 * @param old prior value 
	 * @param values List of concrete (String) values
	 * @return
	 * @throws ScriptEvaluationException
	 */
	public String getValue(final String label, final int tag, final String old, final List values)
	throws ScriptEvaluationException {
		logger.trace("generating value for " + label + " " + values);
		if (!maps.containsKey(label)) {
			throw new ScriptEvaluationException("undefined generator " + label);
		}
		final GeneratorCache cache = (GeneratorCache)maps.get(label);
		return cache.getValue(tag, values, old);
	}
}