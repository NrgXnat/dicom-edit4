/**
 * Copyright (c) 2008-2009 Washington University
 */
package org.nrg.dcm.edit;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
interface ConstraintMatch {
    boolean matches(DicomObject o) throws ScriptEvaluationException;
}
