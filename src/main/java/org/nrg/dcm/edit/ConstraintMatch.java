/*
 * DicomEdit: org.nrg.dcm.edit.ConstraintMatch
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.SortedSet;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
interface ConstraintMatch {
    SortedSet<Long> getTags();
    boolean matches(DicomObject o) throws ScriptEvaluationException;
}
