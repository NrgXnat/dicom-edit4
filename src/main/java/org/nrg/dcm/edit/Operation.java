/*
 * Copyright (c) 2006-2009 Washington University
 */

package org.nrg.dcm.edit;

import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Operation {
    Action makeAction(DicomObject o) throws AttributeException;
    String apply(Map vals) throws ScriptEvaluationException;
    int getTag();
    String getName();
}
