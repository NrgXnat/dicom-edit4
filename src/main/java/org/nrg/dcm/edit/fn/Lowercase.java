/*
 * DicomEdit: org.nrg.dcm.edit.fn.Lowercase
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.objects.DicomObjectI;
import org.nrg.dicom.mizer.values.MizerValueShim;
import org.nrg.dicom.mizer.values.Value;

import java.util.List;
import java.util.Map;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class Lowercase implements ScriptFunction {
    public static final String name = "lowercase";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        if (args == null || args.size() == 0) {
            throw new ScriptEvaluationException(name + " requires one argument");
        }
        return new MizerValueShim(args.get(0)) {
            public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
                return toLower(getValue().on(dicomObject));
            }

            public String on(final Map<Integer,String> map) throws ScriptEvaluationException {
                return toLower(getValue().on(map));
            }
        };
    }

    private static String toLower(final String s) {
        return null == s ? null : s.toLowerCase();
    }
}
