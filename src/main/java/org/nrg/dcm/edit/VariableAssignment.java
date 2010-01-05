/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class VariableAssignment extends AbstractOperation implements Operation {
	private final static String NAME = "ASSIGN-VAR";
	private final static int TAG = 0;
	private final Variable variable;
	private final Value value;
	
	/**
	 * @param name
	 * @param tag
	 */
	public VariableAssignment(final Variable variable, final Value value) {
		super(NAME, TAG);
		this.variable = variable;
		this.value = value;
	}

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
	 */
	public String apply(final Map vals) {
		return value.on(vals);
	}

	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
	 */
	public Action makeAction(final DicomObject o) throws AttributeException {
		return new AbstractAction(getTag()) {
			public void apply() {
				try {
					variable.setInitialValue(value);
				} catch (MultipleInitializationException e) {
					throw new RuntimeException(e);	// TODO: apply() should throw?
				}
			}

			public String toString() {
				return MessageFormat.format("{0}: {1} := {2}",
						new Object[]{getName(), variable, value});
			}
		};
	}
}
