/*
 * DicomBrowser: org.nrg.dcm.edit.Action
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;


/**
 * Represents an action to be performed on specific DICOM attributes
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public interface Action {
    Integer getDifference();
    Integer getRow();
    void setRow(int newRow);
    void apply() throws ScriptEvaluationException;
}
