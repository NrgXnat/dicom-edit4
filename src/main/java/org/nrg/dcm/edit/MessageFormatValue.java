/*
 * DicomBrowser: org.nrg.dcm.edit.MessageFormatValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSortedSet;
import org.dcm4che2.data.DicomObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.MessageFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class MessageFormatValue implements Value {
    private final Logger logger = LoggerFactory.getLogger(MessageFormatValue.class);
    private final Value format;
    private final List<Value> values;
    private final SortedSet<Integer> tags;
    private final Set<Variable> variables;

    public MessageFormatValue(final Value format, final Iterable<? extends Value> values) {
        this.format = format;
        this.values = StreamSupport.stream(values.spliterator(), false).collect(Collectors.toList());

        // Sort out the dependencies
        final Set<Integer> tags = new LinkedHashSet<>();
        final Set<Variable> vars = new LinkedHashSet<>();
        for (final Value value : values) {
            tags.addAll(value.getTags());
            vars.addAll(value.getVariables());
        }
        this.tags = ImmutableSortedSet.copyOf(tags);
        this.variables = Collections.unmodifiableSet(vars);
    }

    public MessageFormatValue(final String format, final Iterable<? extends Value> values) {
        this(new ConstantValue(format), values);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public SortedSet<Integer> getTags() { return tags; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set<Variable> getVariables() { return variables; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o) throws ScriptEvaluationException {
        final Object[] vals = new Object[values.size()];
        logger.trace("format values: {}", values);
        for (int i = 0; i < values.size(); i++) {
            vals[i] = values.get(i).on(o);
        }
        logger.trace("format args: {}", vals);
        return MessageFormat.format(format.on(o), vals);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map<Integer,String> m) throws ScriptEvaluationException {
        final Object[] vals = new Object[values.size()];
        for (int i = 0; i < values.size(); i++) {
            final Value v = values.get(i);
            vals[i] = v.on(m);
        }
        return MessageFormat.format(format.on(m), vals);
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(final Object o) {
        if (o instanceof MessageFormatValue) {
            final MessageFormatValue other = (MessageFormatValue)o;
            return format.equals(other.format) && values.equals(other.values);
        } else {
            return false;
        }
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
        return Objects.hashCode(format, values);
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        final StringBuilder sb = new StringBuilder("format(\"");
        sb.append(format).append("\"");
        for (final Value v : values) {
            sb.append(", ").append(v);
        }
        sb.append(")");
        return sb.toString();
    }
}
