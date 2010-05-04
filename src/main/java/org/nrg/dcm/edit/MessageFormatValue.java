/**
 * Copyright (c) 2009,2010 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class MessageFormatValue implements Value {
	private final Logger logger = LoggerFactory.getLogger(MessageFormatValue.class);
	private final Value format;
	private final List values;
	private final Set tags;
	private final Set variables;

	public MessageFormatValue(final Value format, final Collection values) {
		this.format = format;
		this.values = new ArrayList(values);

		// Sort out the dependencies
		final Set tt = new LinkedHashSet(), tv = new LinkedHashSet();
		for (final Iterator i = this.values.iterator(); i.hasNext(); ) {
			final Value v = (Value)i.next();
			tt.addAll(v.getTags());
			tv.addAll(v.getVariables());
		}
		this.tags = Collections.unmodifiableSet(tt);
		this.variables = Collections.unmodifiableSet(tv);
	}

	public MessageFormatValue(final String format, final Collection values) {
		this(new ConstantValue(format), values);
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#getTags()
	 */
	public Set getTags() { return tags; }

	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#getVariables()
	 */
	public Set getVariables() { return variables; }

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
	 */
	public String on(final DicomObject o) throws ScriptEvaluationException {
		final Object[] vals = new Object[values.size()];
		logger.trace("format values: " + values);
		for (int i = 0; i < values.size(); i++) {
			vals[i] = ((Value)values.get(i)).on(o);
		}
		logger.trace("format args: " + Arrays.asList(vals));
		return MessageFormat.format(format.on(o), vals);
	}

	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.Value#on(java.util.Map)
	 */
	public String on(final Map m) throws ScriptEvaluationException {
		final Object[] vals = new Object[values.size()];
		for (int i = 0; i < values.size(); i++) {
			vals[i] = ((Value)values.get(i)).on(m);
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
		int result = 17;
		result = 37*result + format.hashCode();
		result = 37*result + values.hashCode();
		return result;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		final StringBuffer sb = new StringBuffer("format(\"");
		sb.append(format).append("\"");
		for (final Iterator i = values.iterator(); i.hasNext(); ) {
			sb.append(", ").append(i.next());
		}
		sb.append(")");
		return sb.toString();
	}
}
