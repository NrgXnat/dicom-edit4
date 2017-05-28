/*
 * DicomEdit: org.nrg.dcm.edit.VariableValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.objects.DicomObjectI;
import org.nrg.dicom.mizer.values.AbstractMizerValue;
import org.nrg.dicom.mizer.values.Value;
import org.nrg.dicom.mizer.variables.Variable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 */
public final class VariableValue extends AbstractMizerValue {
    public VariableValue(final Variable variable) {
        _variable = variable;
    }

    /**
     * {@inheritDoc}
     */
    public SortedSet<Long> getTags() { return EMPTY_TAGS; }

    /**
     * {@inheritDoc}
     */
    public Set<Variable> getVariables() {
        return Collections.singleton(_variable);
    }

    /**
     * {@inheritDoc}
     */
    public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
        logger.trace("evaluating " + this);
        final Value value = _variable.getValue();
        logger.trace("primary value = " + value);
        if (value == null) {
            final Value initial = _variable.getInitialValue();
            logger.trace("initial value = " + initial);
            return initial == null ? null : initial.on(dicomObject);
        } else {
            return value.on(dicomObject);
        }
    }

    /**
     * {@inheritDoc}
     */
    public String on(final Map<Integer,String> map) throws ScriptEvaluationException {
        final Value value = _variable.getValue();
        if (null == value) {
            final Value initial = _variable.getInitialValue();
            return null == initial ? null : initial.on(map);
        } else {
            return value.on(map);
        }
    }

    /**
     * {@inheritDoc}
     */
    public void replace(final Variable variable) {
        if (variable.equals(_variable)) {
            _variable = variable;
        }
    }

    /**
     * {@inheritDoc}
     */
    public String toString() {
        return super.toString() + "(" + _variable + ")";
    }

    private static final Logger logger = LoggerFactory.getLogger(VariableValue.class);

    private Variable _variable;
}
