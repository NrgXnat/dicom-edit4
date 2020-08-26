/*
 * DicomBrowser: org.nrg.dcm.edit.AttributeVRMismatchException
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.dcm4che2.data.VR;
import org.dcm4che2.util.TagUtils;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class AttributeVRMismatchException extends AttributeException {
    AttributeVRMismatchException(int tag, VR vr) {
	super("Cannot use DICOM attribute " + TagUtils.toString(tag)
		+ " -- uninterpretable type " + vr);
    }
}
