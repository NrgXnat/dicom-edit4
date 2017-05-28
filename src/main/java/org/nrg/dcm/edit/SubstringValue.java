/*
 * DicomEdit: org.nrg.dcm.edit.SubstringValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.objects.DicomObjectI;
import org.nrg.dicom.mizer.values.Value;
import org.nrg.dicom.mizer.values.MizerValueShim;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 */
public final class SubstringValue extends MizerValueShim {
    public SubstringValue(final Value value, final int beginIndex, final int endIndex) {
        super(value);
        _beginIndex = beginIndex;
        _endIndex = endIndex;
    }

    public SubstringValue(final Value base, final Integer beginIndex, final Integer endIndex) {
        this(base, beginIndex.intValue(), endIndex.intValue());
    }

    /**
     * {@inheritDoc}
     */
    public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
        return substring(getValue().on(dicomObject));
    }

    /**
     * {@inheritDoc}
     */
    public String on(final Map<Integer, String> map) throws ScriptEvaluationException {
        return substring(getValue().on(map));
    }

    private String substring(final String string) throws ScriptEvaluationException {
        if (string == null) {
            return null;
        }
        try {
            return string.substring(_beginIndex, _endIndex);
        } catch (IndexOutOfBoundsException e) {
            throw new ScriptEvaluationException("index out of bounds", e);
        }
    }

    private final int   _beginIndex;
    private final int   _endIndex;
}
