/*
 * DicomBrowser: org.nrg.dcm.edit.VariableValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import com.google.common.collect.ImmutableSortedSet;
import lombok.extern.slf4j.Slf4j;
import org.dcm4che2.data.DicomObject;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
@Slf4j
public final class VariableValue implements Value {
    private final SortedSet<Integer> EMPTY = ImmutableSortedSet.of();
    private final Variable           variable;

    public VariableValue(final Variable variable) {
        this.variable = variable;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public SortedSet<Integer> getTags() {
        return EMPTY;
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set<Variable> getVariables() {
        return Collections.singleton(variable);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o) throws ScriptEvaluationException {
        log.trace("evaluating {}", this);
        final String v = variable.getValue();
        log.trace("primary value = {}", v);
        if (null == v) {
            final Value initial = variable.getInitialValue();
            log.trace("initial value = {}", initial);
            return null == initial ? null : initial.on(o);
        } else {
            return v;
        }
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map<Integer, String> m) throws ScriptEvaluationException {
        final String v = variable.getValue();
        if (null == v) {
            final Value initial = variable.getInitialValue();
            return null == initial ? null : initial.on(m);
        } else {
            return v;
        }
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return super.toString() + " (" + variable + ")";
    }
}
