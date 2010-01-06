/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.List;
import java.util.Map;

import org.dcm4che2.data.DicomObject;

public interface ValueGenerator {
	String valueFor(final DicomObject o, String old, List values) throws ScriptEvaluationException;
	String valueFor(final Map m, String old, List values) throws ScriptEvaluationException;
}