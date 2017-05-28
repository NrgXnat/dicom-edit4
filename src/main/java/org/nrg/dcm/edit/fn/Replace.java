/*
 * DicomEdit: org.nrg.dcm.edit.fn.Replace
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import com.google.common.collect.Sets;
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
 */
public final class Replace implements ScriptFunction {
    public static final String name = "replace";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        final Value original, pre, post;
        try {
            original = args.get(0);
            pre = args.get(1);
            post = args.get(2);
        } catch (IndexOutOfBoundsException e) {
            throw new ScriptEvaluationException(name + " takes three arguments [original, pre, post]", e);
        }

        return new AbstractMizerValue() {
            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(java.util.Map)
             */
            public String on(final Map<Integer, String> m) throws ScriptEvaluationException {
                return original.on(m).replace(pre.on(m), post.on(m));
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
             */
            public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
                return original.on(dicomObject).replace(pre.on(dicomObject), post.on(dicomObject));
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getVariables()
             */
            public Set<Variable> getVariables() {
                final Set<Variable> variables = Sets.newLinkedHashSet();
                variables.addAll(original.getVariables());
                variables.addAll(pre.getVariables());
                variables.addAll(post.getVariables());
                return variables;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getTags()
             */
            public SortedSet<Long> getTags() {
                final SortedSet<Long> tags = Sets.newTreeSet();
                tags.addAll(original.getTags());
                tags.addAll(pre.getTags());
                tags.addAll(post.getTags());
                return tags;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#replaceVariable(org.nrg.dcm.edit.Variable)
             */
            public void replace(final Variable v) {
                original.replace(v);
                pre.replace(v);
                post.replace(v);
            }
        };
    }
}
