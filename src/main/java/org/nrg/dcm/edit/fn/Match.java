/*
 * DicomEdit: org.nrg.dcm.edit.fn.Match
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import com.google.common.base.Joiner;
import com.google.common.collect.Sets;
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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class Match implements ScriptFunction {
    public static final String name = "match";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(List<? extends Value> args) throws ScriptEvaluationException {
        final Value value = args.get(0);
        final Value pattern = args.get(1);
        final int group = ((IntegerValue)args.get(2)).getValue();

        return new AbstractMizerValue() {
            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getVariables()
             */
            public Set<Variable> getVariables() {
                final Set<Variable> vs = Sets.newLinkedHashSet(value.getVariables());
                vs.addAll(pattern.getVariables());
                return vs;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getTags()
             */
            public SortedSet<Long> getTags() {
                final SortedSet<Long> ts = Sets.newTreeSet(value.getTags());
                ts.addAll(pattern.getTags());
                return ts;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
             */
            public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
                return evaluate(value.on(dicomObject), pattern.on(dicomObject), group);
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(java.util.Map)
             */
            public String on(Map<Integer,String> m) throws ScriptEvaluationException {
                return evaluate(value.on(m), pattern.on(m), group);
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#replaceVariable(org.nrg.dcm.edit.Variable)
             */
            public void replace(final Variable var) {
                value.replace(var);
                pattern.replace(var);
            }

            @Override
            public String toString() {
                return "match\"" + pattern + "\" on variables: " + Joiner.on(", ").join(getVariables());
            }
        };
    }

    private static String evaluate(final String value, final String pattern, final int group) {
        if (null == value) {
            return null;
        } else {
            final Matcher m = Pattern.compile(pattern).matcher(value);
            return m.matches() ? m.group(group) : null;
        }
    }
}
