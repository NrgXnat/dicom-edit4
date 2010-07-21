/**
 * Copyright (c) 2006-2010 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.Map;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class Assignment extends AbstractOperation {
	private final Value value;

	public Assignment(final int tag, final Value value) {
		super("Assign", tag);
		this.value = value;
	}

	public Assignment(final Integer tag, final Value value) {
		this(tag.intValue(), value);
	}

	public Assignment(final int tag, final String svalue) {
		this(tag, new ConstantValue(svalue));
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	public boolean equals(Object o) {
		if (o instanceof Assignment) {
			final Assignment oa = (Assignment)o;
			return getTag() == oa.getTag() && value.equals(oa.value);
		} else {
			return false;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	public int hashCode() {
		return this.getTag() + value.hashCode();
	}

	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
	 */
	public Action makeAction(final DicomObject o) throws AttributeException {
		return new AbstractAction(getTag()) {
			public void apply() throws ScriptEvaluationException {
				final int tag = getTag();
				try {
					o.putString(new int[]{tag}, o.vrOf(tag), value.on(o));
				} catch (UnsupportedOperationException e) {
					throw new ScriptEvaluationException("Unable to set attribute "
							+ TagUtils.toString(tag) + " to \"" + value.on(o) + "\"", e);
				}
			}

			public String toString() {
				return MessageFormat.format("{0}: {1} := {2}",
						new Object[]{getName(), TagUtils.toString(getTag()), value});
			}
		};
	}

	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
	 */
	public String apply(final Map vals) throws ScriptEvaluationException {
		return value.on(vals);
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		final StringBuffer sb = new StringBuffer(getName());
		sb.append(" ");
		sb.append(TagUtils.toString(getTag()));
		sb.append(" := ").append(value);
		return sb.toString();
	}
}
