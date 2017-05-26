/*
 * DicomEdit: org.nrg.dcm.edit.fn.HashUID
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.nrg.dicom.mizer.scripts.ScriptFunction;
import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.values.UIDValue;
import org.nrg.dicom.mizer.values.Value;

import java.util.List;

/**
 * Creates a one-way hash UID by first creating a Version 5 UUID (SHA-1 hash) from the provided string,
 * then converting that UUID to a UID.
 * Portions of this code are derived from dcm4che, an MPL 1.1-licensed open source project
 * hosted at http://sourceforge.net/projects/dcm4che.
 *
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 * @author Gunter Zeilinger &lt;gunterze@gmail.com&gt; { original dcm4che implementation of UUID-to-UID conversion }
 *
 */
public final class HashUID implements ScriptFunction {
    public static final String name = "hashUID";

    /* (non-Javadoc)
     * @see org.nrg.dicom.mizer.scripts.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> values) throws ScriptEvaluationException {
        if (values.isEmpty()) {
            throw new ScriptEvaluationException("usage: hashUID[string-to-hash {, optional algorithm-name} ]");
        }

        final Value value = values.get(0);
        return value instanceof UIDValue ? ((UIDValue) value).hashUIDValue() : UIDValue.getHashedUIDValue(value);
    }
}
