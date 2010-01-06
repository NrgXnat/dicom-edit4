/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.dcm.edit;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public abstract class AbstractIndexedLabelGenerator implements ValueGenerator {
	protected abstract boolean isAvailable(final String label); 
	
	public NumberFormat buildFormatter(final int len) {
		final StringBuilder sb = new StringBuilder();
		for (int i = 0; i < len; i++) {
			sb.append("0");
		}
		return new DecimalFormat(sb.toString());
	}
	
	private String valueFor(final String old, final String format) {
		final int offset = format.indexOf('#');
		int end = offset;
		while ('#' == format.charAt(end)) {
			end++;
		}
		final int len = end - offset;
		final NumberFormat nf = buildFormatter(len);
		
		final StringBuilder sb = new StringBuilder(format);

		for (int i = 1; true; i++) {
			final String label = sb.replace(len, end, nf.format(i)).toString();
			if (isAvailable(label)) {
				return label;
			}
		}
	}
	
	private final Value getFormat(final List values) throws ScriptEvaluationException {
		try {
			return (Value)values.get(0);
		} catch (IndexOutOfBoundsException e) {
			try {
				throw new ScriptEvaluationException(this.getClass().getField("name").get(null)
						+ " requires format argument");
			} catch (IllegalArgumentException e1) {
				throw new RuntimeException(e1);
			} catch (SecurityException e1) {
				throw new RuntimeException(e1);
			} catch (IllegalAccessException e1) {
				throw new RuntimeException(e1);
			} catch (NoSuchFieldException e1) {
				throw new RuntimeException(e1);
			}
		}
	}
	
	public final String valueFor(final DicomObject o, String old, List values)
	throws ScriptEvaluationException {
		return valueFor(old, getFormat(values).on(o));
	}
	
	public final String valueFor(final Map m, String old, List values)
	throws ScriptEvaluationException {
		return valueFor(old, getFormat(values).on(m));
	}
}
