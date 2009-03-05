/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.io;

import java.io.File;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class PresuffixFileMapper implements FileMapper {
    private final String presuffix;
    
    public PresuffixFileMapper(final String presuffix) {
	this.presuffix = presuffix;
    }
    
    
    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.FileMapper#map(java.io.File)
     */
    public File map(final File original) {
	final File dir = original.getParentFile();
	final StringBuffer name = new StringBuffer(original.getName());
	final int presuffixLoc = name.lastIndexOf(".");
	if (presuffixLoc < 0) {
	    name.append(presuffix);
	} else {
	    name.insert(presuffixLoc, presuffix);
	}
	return new File(dir, name.toString());
    }
}
