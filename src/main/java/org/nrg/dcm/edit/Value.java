/*
 * DicomBrowser: org.nrg.dcm.edit.Value
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public interface Value {
    Set<Variable> getVariables();
    SortedSet<Integer> getTags();
    String on(DicomObject o) throws ScriptEvaluationException;
    String on(Map<Integer,String> m) throws ScriptEvaluationException;
}
