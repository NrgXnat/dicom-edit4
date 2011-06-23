/**
 * Copyright (c) 2009-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class SingleTagValue implements Value {
    private final int tag;

    public SingleTagValue(final int tag) {
        this.tag = tag;
    }

    public SingleTagValue(final Integer tag) { this(tag.intValue()); }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public Set getTags() {
        return Collections.singleton(new Integer(tag));
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set getVariables() {
        return Collections.EMPTY_SET;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o)
    throws ScriptEvaluationException {
        try {
            return DicomUtils.getString(o, tag);
        } catch (AttributeVRMismatchException e) {
            throw new ScriptEvaluationException(e);
        }
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map m) {
        final Object v = m.get(new Integer(tag));
        if (null == v) {
            return null;
        } else if (v instanceof Collection) {
            return DicomUtils.join(((Collection)v).toArray(), ",");
        } else {
            return v.toString();
        }
    }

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
        return tag;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        final StringBuffer sb = new StringBuffer("value-of");
        return sb.append(TagUtils.toString(tag)).toString();
    }
}
