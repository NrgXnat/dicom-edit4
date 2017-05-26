/*
 * DicomEdit: org.nrg.dcm.edit.AbstractIndexedLabelFunction
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import com.google.common.base.Joiner;
import org.apache.commons.lang3.StringUtils;
import org.nrg.dicom.mizer.exceptions.ScriptEvaluationException;
import org.nrg.dicom.mizer.objects.DicomObjectI;
import org.nrg.dicom.mizer.scripts.ScriptFunction;
import org.nrg.dicom.mizer.values.AbstractMizerValue;
import org.nrg.dicom.mizer.values.Value;
import org.nrg.dicom.mizer.variables.Variable;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 */
public abstract class AbstractIndexedLabelFunction implements ScriptFunction {
    protected abstract boolean isAvailable(String label) throws ScriptEvaluationException;

    private Value getFormat(final List<? extends Value> values)
            throws ScriptEvaluationException {
        try {
            return values.get(0);
        } catch (IndexOutOfBoundsException e) {
            try {
                throw new ScriptEvaluationException(getClass().getField("name").get(null) + " requires format argument");
            } catch (IllegalArgumentException | SecurityException | NoSuchFieldException | IllegalAccessException e1) {
                throw new RuntimeException(e1);
            }
        }
    }

    /* (non-Javadoc)
     * @see org.nrg.dicom.mizer.scripts.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        final Value format = getFormat(args);
        return new AbstractMizerValue() {
            @Override
            public Set<Variable> getVariables() {
                return format.getVariables();
            }

            @Override
            public void replace(final Variable variable) {
                format.replace(variable);
            }

            @Override
            public SortedSet<Long> getTags() {
                return format.getTags();
            }

            @Override
            public String on(final DicomObjectI dicomObject) throws ScriptEvaluationException {
                return valueFor(format.on(dicomObject));
            }

            @Override
            public String on(final Map<Integer, String> m) throws ScriptEvaluationException {
                return valueFor(format.on(m));
            }

            @Override
            public String toString() {
                return "Format \"" + format + "\" on variables: " + Joiner.on(", ").join(getVariables());
            }

            private NumberFormat buildFormatter(final int len) {
                final StringBuilder sb = new StringBuilder();
                for (int i = 0; i < len; i++) {
                    sb.append("0");
                }
                return new DecimalFormat(sb.toString());
            }

            private String valueFor(final String format) throws ScriptEvaluationException {
                if (StringUtils.isBlank(format) || !format.contains("#")) {
                    return "";
                }
                final int offset = format.indexOf('#');
                if (-1 == offset) {
                    return "";
                }
                int end = offset;
                while (end < format.length() && '#' == format.charAt(end)) {
                    end++;
                }

                final NumberFormat nf = buildFormatter(end - offset);

                final StringBuilder sb = new StringBuilder(format);

                for (int i = 0; true; i++) {
                    final String label = sb.replace(offset, end, nf.format(i)).toString();
                    if (isAvailable(label)) {
                        return label;
                    }
                }
            }

        };
    }
}
