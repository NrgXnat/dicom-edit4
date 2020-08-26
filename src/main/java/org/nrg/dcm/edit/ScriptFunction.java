/*
 * DicomBrowser: org.nrg.dcm.edit.ScriptFunction
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.List;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public interface ScriptFunction {
    Value apply(List<? extends Value> args) throws ScriptEvaluationException;
}
