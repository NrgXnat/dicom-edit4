/*
 * DicomEdit: org.nrg.dcm.edit.fn.UrlEncode
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;
import org.nrg.dcm.edit.Variable;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class UrlEncode implements ScriptFunction {
    public static final String name = "urlEncode";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        final Value v;
        try {
            v = args.get(0);
        } catch (IndexOutOfBoundsException e) {
            throw new ScriptEvaluationException(name + " requires one argument");
        }
        return new Value() {
            public String on(Map<Integer,String> m) throws ScriptEvaluationException {
                return encode(v.on(m));
            }

            public String on(DicomObject o) throws ScriptEvaluationException {
                return encode(v.on(o));
            }

            public Set<Variable> getVariables() { return v.getVariables(); }

            public SortedSet<Long> getTags() { return v.getTags(); }
            
            public void replace(final Variable var) {
                v.replace(var);
            }
        };
    }

    private static String encode(final String s) {
        try {
        return null == s ? null : URLEncoder.encode(s, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}
