/**
 * Copyright (c) 2008-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public final class GeneratedAssignment extends AbstractOperation {
	public final static class NoGeneratorDefined extends RuntimeException {
		private final static long serialVersionUID = 1L;

		public NoGeneratorDefined(final String label) {
			super("no generator defined for label " + label);
		}
	}

	private final GeneratorScope scope;
	private final String label;

	public GeneratedAssignment(final GeneratorScope scope, final int tag, final String label) {
		super("Assign-NEW", tag);
		this.scope = scope;
		this.label = label;
	}

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
	 */
	public String apply(Map vals) {
		final int tag = getTag();
		return scope.getValue(label, tag, (String)vals.get(new Integer(tag)));
	}

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
	 */
	public Action makeAction(final DicomObject o) throws AttributeException {
		final int tag = getTag();
		return new AbstractAction(tag) {
			public void apply() {
				final String v = o.getString(tag);  // TODO: arguably should be smarter about various VRs
				if (null != v) {
					o.putString(tag, o.vrOf(tag), scope.getValue(label, tag, v));
				}
			}
		};
	}
}
