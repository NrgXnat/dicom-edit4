/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.dcm4che2.data.DicomObject;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public final class Echo implements Operation {
    private final static String LINE_SEPARATOR = System.getProperty("line.separator");
    private final String format;
    private final List values;

    public Echo(final String message) {
	this(message, null);
    }
    
    public Echo(final String format, final Collection values) {
	this.format = format;
	this.values = (null == values) ? Collections.EMPTY_LIST : new ArrayList(values);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
     */
    public Action makeAction(final DicomObject o) {
	final String message;
	if (format == null) {
	    final StringBuffer sb = new StringBuffer();
		for (final Iterator ti = values.iterator(); ti.hasNext(); ) {
		final Value value = (Value)ti.next();
		    try {
		final String vs = value.toString();
		final String v = value.on(o);
		sb.append(value);
		if (!vs.equals(v)) {
		    sb.append(" -> ").append(v);
		}
		sb.append(LINE_SEPARATOR);
	    } catch (ScriptEvaluationException e) {
		sb.append("[uninterpretable ").append(value).append("]");
	    }
		}

	    message = sb.toString();
	} else {
	    final Object[] args = new String[values.size()];
	    for (int i = 0; i < values.size(); i++) {
		try {
		    args[i] = ((Value)values.get(i)).on(o);
		} catch (ScriptEvaluationException e) {
		    args[i] = "[uninterpretable " + values.get(i) + "]";
		}
	    }
	    message = MessageFormat.format(format, args);
	}

	return new AbstractAction(0) {
	    public void apply() { System.out.print(message); }
	    public String toString() { return getName() + ": " + message; }
	};
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
     */
    public String apply(final Map vals) { return null; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getTag()
     */
    public int getTag() { return -1; }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
	final StringBuffer sb = new StringBuffer(getName());
	if (format != null) {
	    sb.append("\"");
	    sb.append(format);
	    sb.append("\"");
	}
	if (!values.isEmpty()) {
	    sb.append(" using ");
	    sb.append(values);
	}
	return sb.toString();
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return "Echo"; }
}
