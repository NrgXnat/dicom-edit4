/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Value {
    Set getVariables();
    Set getTags();
    String on(DicomObject o) throws ScriptEvaluationException;
    String on(Map m) throws ScriptEvaluationException;
}
