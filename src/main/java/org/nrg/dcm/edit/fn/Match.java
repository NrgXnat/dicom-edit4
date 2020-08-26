/*
 * DicomBrowser: org.nrg.dcm.edit.fn.Match
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.*;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class Match implements ScriptFunction {
    public static final String name = "match";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(List<? extends Value> args) {
        final Value value = args.get(0);
        final Value pattern = args.get(1);
        final int group = ((IntegerValue)args.get(2)).getValue();
        return new Value() {
            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getVariables()
             */
            public Set<Variable> getVariables() {
                final Set<Variable> vs = new LinkedHashSet<>(value.getVariables());
                vs.addAll(pattern.getVariables());
                return vs;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getTags()
             */
            public SortedSet<Integer> getTags() {
                final SortedSet<Integer> ts = new TreeSet<>(value.getTags());
                ts.addAll(pattern.getTags());
                return ts;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
             */
            public String on(DicomObject o) throws ScriptEvaluationException {
                return evaluate(value.on(o), pattern.on(o), group);
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(java.util.Map)
             */
            public String on(Map<Integer,String> m) throws ScriptEvaluationException {
                return evaluate(value.on(m), pattern.on(m), group);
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
