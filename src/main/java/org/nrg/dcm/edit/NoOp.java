/*
 * Copyright (c) 2006-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;

import com.google.common.collect.ImmutableSortedSet;

/**
 * Null operation
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class NoOp extends AbstractOperation {
    private static final SortedSet<Integer> EMPTY = ImmutableSortedSet.of();
    private static final String id = "NoOp";

    public NoOp() { super(id); }

    public Action makeAction(DicomObject o) throws AttributeException {
        return new Action() {
            public void apply() {}
            public String toString() { return id; }
            public SortedSet<Integer> getTags() { return EMPTY; }
        };
    }

    public String apply(Map<Integer,String> vals) {
        return null;
    }

    /*
     * all NoOp objects are equivalent
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) { return o instanceof NoOp; }

    public SortedSet<Integer> getAffectedTags() { return EMPTY; }
    public SortedSet<Integer> getRequiredTags() { return EMPTY; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() { return 41; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() { return id; }
}
