/**
 * Copyright (c) 2009,2010 Washington University
 */
package org.nrg.dcm.edit;

import java.util.List;

public interface ValueGenerator {
	/**
	 * Returns a new value to replace the provided previous value.
	 * @param old previous value
	 * @param values concrete (String) values of generator parameters
	 * @return generated value
	 * @throws ScriptEvaluationException
	 */
	String valueFor(String old, List values) throws ScriptEvaluationException;
}