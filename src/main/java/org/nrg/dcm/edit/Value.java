/**
 * Copyright (c) 2009-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public interface Value {
    Set<Variable> getVariables();
    void replace(Variable v);
    SortedSet<Long> getTags();
    String on(DicomObject o) throws ScriptEvaluationException;
    String on(Map<Integer,String> m) throws ScriptEvaluationException;
}
