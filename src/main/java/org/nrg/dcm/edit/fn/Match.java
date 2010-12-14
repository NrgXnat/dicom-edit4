/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.IntegerValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class Match implements ScriptFunction {
    public static final String name = "match";
    
    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(List args) throws ScriptEvaluationException {
        final Value value = (Value)args.get(0);
        final Value pattern = (Value)args.get(1);
        final int group = ((IntegerValue)args.get(2)).getValue();
        return new Value() {
            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getVariables()
             */
            public Set getVariables() {
                final Set vs = new LinkedHashSet(value.getVariables());
                vs.addAll(pattern.getVariables());
                return vs;
            }
            
            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getTags()
             */
            public Set getTags() {
                final Set ts = new LinkedHashSet(value.getTags());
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
            public String on(Map m) throws ScriptEvaluationException {
                return evaluate(value.on(m), pattern.on(m), group);
            }
        };
    }

    private static String evaluate(final String value, final String pattern, final int group) {
        final Matcher m = Pattern.compile(pattern).matcher(value);
        return m.matches() ? m.group(group) : null;
    }
}
