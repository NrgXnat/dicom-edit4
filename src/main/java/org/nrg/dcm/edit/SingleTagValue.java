/**
 * Copyright (c) 2009-2013 Washington University School of Medicine
 */
package org.nrg.dcm.edit;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.dcm4che2.data.BasicDicomObject;
import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.VR;
import org.dcm4che2.util.TagUtils;

import com.google.common.collect.ImmutableSortedSet;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class SingleTagValue implements Value {
    private static final DicomObject templo = new BasicDicomObject();
    private final long tag;
    private final VR vr;

    public SingleTagValue(final int tag, final VR vr) {
        this.tag = tag;
        this.vr = vr;
    }
    
    public SingleTagValue(final int tag) {
        this(tag, templo.vrOf(tag));
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public SortedSet<Long> getTags() {
        return ImmutableSortedSet.of(tag);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set<Variable> getVariables() {
        return Collections.emptySet();
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o)
    throws ScriptEvaluationException {
        try {
            return DicomUtils.getString(o, (int)tag);
        } catch (AttributeVRMismatchException e) {
            throw new ScriptEvaluationException(e);
        }
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map<Integer,String> m) {
        return m.get(Long.valueOf(tag).intValue());
    }
    
    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#replaceVariable(org.nrg.dcm.edit.Variable)
     */
    public void replace(final Variable _) {}

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(final Object o) {
        return o instanceof SingleTagValue && tag == ((SingleTagValue)o).tag;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
        return (int)tag;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "value-of" + TagUtils.toString((int)tag);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#vr()
     */
    public VR vr() { return vr; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#vrOn(org.dcm4che2.data.DicomObject)
     */
    public VR vrOn(final DicomObject o) {
        final VR dictvr = o.vrOf((int)tag);
        if (VR.UN.equals(dictvr) && o.contains((int)tag)) {
            // tag doesn't appear in dictionary, so try for a matching element in the source object
            final DicomElement e = o.get((int)tag);
            return e.vr();
        } else {
            return dictvr;
        }
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#bytesOn(org.dcm4che2.data.DicomObject)
     */
    public byte[] bytesOn(final DicomObject o) {
        return o.getBytes((int)tag);
    }
}
