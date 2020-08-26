/*
 * DicomBrowser: org.nrg.dcm.edit.GeneratorScope
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
@Slf4j
public final class GeneratorScope {
    private final Map<String, GeneratorCache> maps = new HashMap<>();

    private interface GeneratorCache {
        String getValue(final int tag, final Iterable<String> params, final String old) throws ScriptEvaluationException;
    }

    private static final class TagCache implements GeneratorCache {
        private final Map<Integer, Map<String, String>> attrs = new HashMap<>();
        private final ValueGenerator                    generator;

        TagCache(final ValueGenerator generator) {
            this.generator = generator;
        }

        public String getValue(final int tag, final Iterable<String> params, final String old)
                throws ScriptEvaluationException {

            final Integer key = tag;
            if (!attrs.containsKey(key)) {
                attrs.put(key, new HashMap<>());
            }
            final Map<String, String> valueMap = attrs.get(key);
            final String              current  = valueMap.get(old);
            if (null == current) {
                final String generated = generator.valueFor(old, params);
                valueMap.put(old, generated);
                return generated;
            }
            return current;
        }
    }

    public void setGenerator(final String label, final ValueGenerator generator) {
        maps.put(label, new TagCache(generator));
    }

    /**
     * @param label  The label
     * @param tag    The tag
     * @param old    prior value
     * @param values concrete (String) values
     *
     * @return The value for the specified label
     *
     * @throws ScriptEvaluationException When an error occurs evaluating the values
     */
    public String getValue(final String label, final int tag, final String old, final Iterable<String> values) throws ScriptEvaluationException {
        log.trace("generating value for {} {}", label, values);
        if (!maps.containsKey(label)) {
            throw new ScriptEvaluationException("undefined generator " + label);
        }
        return maps.get(label).getValue(tag, values, old);
    }
}