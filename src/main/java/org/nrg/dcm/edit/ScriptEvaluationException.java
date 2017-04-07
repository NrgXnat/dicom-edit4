/*
 * DicomEdit: org.nrg.dcm.edit.ScriptEvaluationException
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public class ScriptEvaluationException extends Exception {
    /**
     * Creates a new exception with the specified message.
     *
     * @param message The detailed exception message.
     */
    public ScriptEvaluationException(final String message) {
        super(message);
    }

    /**
     * Creates a new exception with the specified root cause.
     *
     * @param cause The root cause of the exception.
     */
    public ScriptEvaluationException(final Throwable cause) {
        super(cause);
    }

    /**
     * Creates a new exception with the specified message and root cause.
     *
     * @param message The detailed exception message.
     * @param cause   The root cause of the exception.
     */
    public ScriptEvaluationException(String message, Throwable cause) {
        super(message, cause);
    }
}
