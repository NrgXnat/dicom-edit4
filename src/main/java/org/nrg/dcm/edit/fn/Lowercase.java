/*
 * DicomEdit: org.nrg.dcm.edit.fn.Lowercase
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import com.google.common.base.Joiner;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.objects.DicomObjectI;
import org.nrg.dicom.mizer.values.AbstractMizerValue;
import org.nrg.dicom.mizer.values.Value;
import org.nrg.dicom.mizer.variables.Variable;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class Lowercase implements ScriptFunction {
    public static final String name = "lowercase";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        if (args == null || args.size() == 0) {
            throw new ScriptEvaluationException(name + " requires one argument");
        }
        final Value value = args.get(0);
        return new AbstractMizerValue(value) {
            @Override
            public Set<Variable> getVariables() {
                return value.getVariables();
            }

            @Override
            public void replace(final Variable variable) {
                value.replace(variable);
            }

            @Override
            public SortedSet<Long> getTags() {
                return value.getTags();
            }

            @Override
            public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
                return toLower(value.on(dicomObject));
            }

            @Override
            public String on(final Map<Integer,String> map) throws ScriptEvaluationException {
                return toLower(value.on(map));
            }

            @Override
            public String toString() {
                return "lowercase \"" + value + "\" on variables: " + Joiner.on(", ").join(getVariables());
            }
        };
    }

    private static String toLower(final String s) {
        return null == s ? null : s.toLowerCase();
    }
}
