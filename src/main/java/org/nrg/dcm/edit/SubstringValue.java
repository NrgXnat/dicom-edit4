/*
 * DicomEdit: org.nrg.dcm.edit.SubstringValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class SubstringValue implements Value {
    private Value base;
    private final int beginIndex, endIndex;

    public SubstringValue(final Value base, final int beginIndex, final int endIndex) {
        this.base = base;
        this.beginIndex = beginIndex;
        this.endIndex = endIndex;
    }

    public SubstringValue(final Value base, final Integer beginIndex, final Integer endIndex) {
        this(base, beginIndex.intValue(), endIndex.intValue());
    }


    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public SortedSet<Long> getTags() { return base.getTags(); }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set<Variable> getVariables() { return base.getVariables(); }


    private String substring(final String s) throws ScriptEvaluationException {
        if (null == s) {
            return null;
        }
        try {
            return s.substring(beginIndex, endIndex);
        } catch (IndexOutOfBoundsException e) {
            throw new ScriptEvaluationException("index out of bounds", e);
        }
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o) throws ScriptEvaluationException {
        return substring(base.on(o));
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map<Integer,String> m) throws ScriptEvaluationException {
        return substring(base.on(m));
    }
    
    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#replaceVariable(org.nrg.dcm.edit.Variable)
     */
    public void replace(final Variable v) {
        base.replace(v);
    }
}
