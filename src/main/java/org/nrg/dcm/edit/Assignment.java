/**
 * Copyright (c) 2006-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSortedSet;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class Assignment extends AbstractOperation {
    private final int tag;
    private final Value value;

    public Assignment(final int tag, final Value value) {
        super("Assign");
        this.tag = tag;
        this.value = value;
    }

    public Assignment(final Integer tag, final Value value) {
        this(tag.intValue(), value);
    }

    public Assignment(final int tag, final String svalue) {
        this(tag, new ConstantValue(svalue));
    }

    public SortedSet<Integer> getAffectedTags() {
        return ImmutableSortedSet.of(tag);
    }

    public SortedSet<Integer> getRequiredTags() {
        return value.getTags();
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) {
        if (o instanceof Assignment) {
            final Assignment oa = (Assignment)o;
            return tag == oa.tag && value.equals(oa.value);
        } else {
            return false;
        }
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(tag), value);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
     */
    public Action makeAction(final DicomObject o) throws ScriptEvaluationException {
        final String v = value.on(o);
        return new Action() {
            public void apply() throws ScriptEvaluationException {
                try {
                    o.putString(new int[]{tag}, o.vrOf(tag), v);
                } catch (UnsupportedOperationException e) {
                    throw new ScriptEvaluationException("Unable to set attribute "
                            + TagUtils.toString(tag) + " to \"" + v + "\"", e);
                }
            }

            public SortedSet<Integer> getTags() {
                return ImmutableSortedSet.of(tag);
            }

            public String toString() {
                return MessageFormat.format("{0}: {1} := {2}",
                        new Object[]{getName(), TagUtils.toString(tag), value});
            }
        };
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
     */
    public String apply(final Map<Integer,String> vals) throws ScriptEvaluationException {
        return value.on(vals);
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        final StringBuffer sb = new StringBuffer(getName());
        sb.append(" ");
        sb.append(TagUtils.toString(tag));
        String v;
        try {
            v = value.on(new HashMap<Integer,String>());
        } catch (ScriptEvaluationException e) {
            v = value.toString();
        }
        sb.append(" := ").append(v);
        return sb.toString();
    }
}
