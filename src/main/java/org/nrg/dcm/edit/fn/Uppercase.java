/**
 * Copyright (c) 2010,2011 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class Uppercase implements ScriptFunction {
    public static final String name = "uppercase";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List args) throws ScriptEvaluationException {
        final Value v;
        try {
            v = (Value)args.get(0);
        } catch (IndexOutOfBoundsException e) {
            throw new ScriptEvaluationException(name + " requires one argument");
        }
        return new Value() {
            public String on(Map m) throws ScriptEvaluationException {
                return toUpper(v.on(m));
            }

            public String on(DicomObject o) throws ScriptEvaluationException {
                return toUpper(v.on(o));
            }

            public Set getVariables() { return v.getVariables(); }

            public Set getTags() { return v.getTags(); }
        };
    }

    private static String toUpper(final String s) {
        return null == s ? null : s.toUpperCase();
    }
}
