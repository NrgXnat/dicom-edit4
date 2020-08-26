/*
 * DicomBrowser: org.nrg.dcm.edit.GeneratedValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import com.google.common.collect.ImmutableList;
import org.dcm4che2.data.DicomObject;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class GeneratedValue implements Value {
    private final GeneratorScope      _scope;
    private final int                 _tag;
    private final String              _label;
    private final List<Value>         _parameters;
    private final SortedSet<Integer>  _tags;
    private final SortedSet<Variable> _variables;

    public GeneratedValue(final GeneratorScope scope, final int tag, final String label, final List<Value> parameters) {
        _scope = scope;
        _tag = tag;
        _label = label;
        _parameters = ImmutableList.copyOf(parameters);
        _tags = parameters.stream().map(Value::getTags).flatMap(Collection::stream).collect(Collectors.toCollection(TreeSet::new));
        _variables = parameters.stream().map(Value::getVariables).flatMap(Collection::stream).collect(Collectors.toCollection(TreeSet::new));
    }


    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public SortedSet<Integer> getTags() {
        return _tags;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set<Variable> getVariables() {
        return _variables;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject dicomObject) throws ScriptEvaluationException {
        final List<String> values = _parameters.parallelStream().map(value -> on(value, dicomObject)).collect(Collectors.toList());
        return _scope.getValue(_label, _tag, dicomObject.getString(_tag), values);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map<Integer, String> map) throws ScriptEvaluationException {
        final List<String> values = _parameters.parallelStream().map(value -> on(value, map)).collect(Collectors.toList());
        return _scope.getValue(_label, _tag, map.get(_tag), values);
    }

    private static String on(final Value value, final DicomObject dicomObject) {
        try {
            return value.on(dicomObject);
        } catch (ScriptEvaluationException e) {
            throw new RuntimeException(e);
        }
    }

    private static String on(final Value value, final Map<Integer, String> map) {
        try {
            return value.on(map);
        } catch (ScriptEvaluationException e) {
            throw new RuntimeException(e);
        }
    }
}
