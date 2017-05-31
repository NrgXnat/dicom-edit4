/*
 * DicomEdit: org.nrg.dcm.edit.fn.Substring
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.objects.DicomObjectI;
import org.nrg.dicom.mizer.values.AbstractMizerValue;
import org.nrg.dicom.mizer.values.IntegerValue;
import org.nrg.dicom.mizer.values.Value;
import org.nrg.dicom.mizer.variables.Variable;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 */
public final class Substring implements ScriptFunction {
    public static final String name = "substring";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        try {
            final Value value = args.get(0);
            final int   start = ((IntegerValue) args.get(1)).getValue();
            final int   end   = ((IntegerValue) args.get(2)).getValue();
            return new AbstractMizerValue() {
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

                public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
                    return value.on(dicomObject).substring(start, end);
                }

                public String on(Map<Integer, String> m) throws ScriptEvaluationException {
                    return value.on(m).substring(start, end);
                }
            };
        } catch (ClassCastException e) {
            throw new ScriptEvaluationException("substring[ string, start{integer}, end{integer}]");
        }
    }
}
