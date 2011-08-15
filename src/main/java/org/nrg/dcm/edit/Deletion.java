/**
 * Copyright (c) 2009,2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;

import com.google.common.collect.ImmutableSortedSet;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class Deletion extends AbstractOperation {
    private final int tag;

    public Deletion(final int tag) {
        super("Delete");
        this.tag = tag;
    }

    public Action makeAction(final DicomObject o) throws AttributeException {
        return new Action() {
            public void apply() { o.remove(tag); }

            public SortedSet<Integer> getTags() {
                return ImmutableSortedSet.of(tag);
            }

            public String toString() {
                return getName() + " " + TagUtils.toString(tag);
            }
        };
    }

    public String apply(Map<Integer,String> vals) { return null; }

    public SortedSet<Integer> getAffectedTags() {
        return ImmutableSortedSet.of(tag);
    }

    public SortedSet<Integer> getRequiredTags() {
        return ImmutableSortedSet.of();
    }
    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "Delete " + TagUtils.toString(tag);
    }
}
