/*
 * DicomBrowser: org.nrg.dcm.edit.Operation
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public interface Operation {
    String KEEP        = "Keep";
    String ASSIGN      = "Assign";
    String CLEAR       = "Clear";
    String DELETE      = "Delete";
    String ADD         = "Addition";
    String CLEAR_VALUE = "";
    String SEQUENCE    = "SQ";

    /**
     * Creates an Action that is a concrete implementation of applying this
     * Operation to the given DicomObject.
     *
     * @param o DicomObject to act on
     *
     * @return
     *
     * @throws AttributeException
     */
    Action makeAction(DicomObject o) throws AttributeException, ScriptEvaluationException;

    /**
     * Compute the value that results from applying this Operation to
     * the given object context.
     *
     * @param vals Map:Tag(Integer) -> Value(String) representing the object of the operation
     *
     * @return String value
     *
     * @throws ScriptEvaluationException
     */
    String apply(Map<Integer, String> vals) throws ScriptEvaluationException;

    boolean affects(int tag);

    /**
     * Maximum tag value potentially required for or modified by this operation.
     *
     * @return
     */
    int getTopTag();

    /**
     * Returns the name of this operation
     *
     * @return String name of this operation
     */
    String getName();

    Operation clone() throws CloneNotSupportedException;
}
