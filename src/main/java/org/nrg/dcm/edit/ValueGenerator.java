/*
 * DicomBrowser: org.nrg.dcm.edit.ValueGenerator
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public interface ValueGenerator {
    /**
     * Returns a new value to replace the provided previous value.
     * @param old previous value
     * @param values concrete (String) values of generator parameters
     * @return generated value
     * @throws ScriptEvaluationException
     */
    String valueFor(String old, Iterable<String> values) throws ScriptEvaluationException;
}