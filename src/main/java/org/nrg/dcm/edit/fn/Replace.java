/*
 * DicomBrowser: org.nrg.dcm.edit.fn.Replace
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;
import org.nrg.dcm.edit.Variable;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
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

        return new Value() {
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
            public String on(final DicomObject o) throws ScriptEvaluationException {
                return original.on(o).replace(pre.on(o), post.on(o));
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getVariables()
             */
            public Set<Variable> getVariables() {
                final Set<Variable> variables = new LinkedHashSet<>();
                variables.addAll(original.getVariables());
                variables.addAll(pre.getVariables());
                variables.addAll(post.getVariables());
                return variables;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getTags()
             */
            public SortedSet<Integer> getTags() {
                final SortedSet<Integer> tags = new TreeSet<>();
                tags.addAll(original.getTags());
                tags.addAll(pre.getTags());
                tags.addAll(post.getTags());
                return tags;
            }
        };
    }
}
