/*
 * DicomBrowser: org.nrg.dcm.edit.ScriptEvaluationException
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class ScriptEvaluationException extends Exception {
    /**
     * @param message
     */
    public ScriptEvaluationException(final String message) {
	super(message);
    }

    /**
     * @param cause
     */
    public ScriptEvaluationException(final Throwable cause) {
	super(cause);
    }

    /**
     * @param message
     * @param cause
     */
    public ScriptEvaluationException(String message, Throwable cause) {
	super(message, cause);
    }
}
