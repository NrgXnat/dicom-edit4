/*
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import org.dcm4che2.util.TagUtils;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public class AttributeMissingException extends AttributeException {
    static final long serialVersionUID = 1;

    public AttributeMissingException(int tag) {
	super("Cannot use DICOM attribute " + TagUtils.toString(tag)
		+ ": attribute is missing");
    }
}
