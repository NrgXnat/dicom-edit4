/**
 * Copyright (c) 2006-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.SortedSet;

/**
 * Represents an action to be performed on specific DICOM attributes
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public interface Action {
    /**
     * @return the tags of the affected attributes
     */
    SortedSet<Integer> getTags();

    /**
     * Performs the associated action.
     */
    void apply() throws ScriptEvaluationException;
}
