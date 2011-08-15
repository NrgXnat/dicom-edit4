/**
 * Copyright (c) 2006-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.VR;
import org.dcm4che2.util.StringUtils;
import org.dcm4che2.util.TagUtils;

import com.google.common.collect.ImmutableSortedSet;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
abstract class AbstractValueConstraint implements ConstraintMatch {
    private final int tag;
    private final Value toMatch;

    AbstractValueConstraint(final int tag, final Value toMatch) {
        this.tag = tag;
        this.toMatch = toMatch;
    }

    abstract protected boolean matches(String pattern, String value);

    public SortedSet<Integer> getTags() {
        return ImmutableSortedSet.of(tag);
    }

    final public boolean matches(final DicomObject o) throws ScriptEvaluationException {
        if (o.contains(tag)) {
            final VR vr = o.vrOf(tag);
            final String value;
            if (VR.SQ == vr) { 
                throw new RuntimeException("can't use SQ type attribute for constraint");
            } else if (VR.UN == vr) {
                value = o.getString(tag);
            } else {
                value = StringUtils.join(o.getStrings(tag), '\\');
            }
            return matches(toMatch.on(o), value);
        } else
            return false;
    }

    public String toString(final String operation) {
        return "Constraint: " + TagUtils.toString(tag) + " " + operation + " " + toMatch;
    }
}
