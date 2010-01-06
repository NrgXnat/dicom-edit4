/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.IntegerValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class Substring implements ScriptFunction {
	public static final String name = "substring";
	
	/* (non-Javadoc)
	 * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
	 */
	public Value apply(final List args) throws ScriptEvaluationException {
		final Value s = (Value)args.get(0);
		final int start;
		final int end;
		try {
			start = ((IntegerValue)args.get(1)).getValue();
			end = ((IntegerValue)args.get(2)).getValue();
		} catch (ClassCastException e) {
			throw new ScriptEvaluationException("substring[ string, start{integer}, end{integer}]");
		}
		return new Value() {
		    public Set getVariables() { return s.getVariables(); }
		    public Set getTags() { return s.getTags(); }
		    public String on(DicomObject o) throws ScriptEvaluationException {
		    	return s.on(o).substring(start, end);
		    }
		    public String on(Map m) throws ScriptEvaluationException {
		    	return s.on(m).substring(start, end);
		    }
		};
	}
}
