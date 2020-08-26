/*
 * DicomBrowser: org.nrg.dcm.edit.AttributeMissingException
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.dcm4che2.util.TagUtils;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class AttributeMissingException extends AttributeException {
    public AttributeMissingException(int tag) {
	super("Cannot use DICOM attribute " + TagUtils.toString(tag)
		+ ": attribute is missing");
    }
}
