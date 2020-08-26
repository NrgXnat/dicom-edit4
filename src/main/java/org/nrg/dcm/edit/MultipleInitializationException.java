/*
 * DicomBrowser: org.nrg.dcm.edit.MultipleInitializationException
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class MultipleInitializationException extends Exception {
    public MultipleInitializationException(final Variable v, final Value value) {
	super("Attempted to reinitialize variable " + v + " -> " + value);
    }
}
