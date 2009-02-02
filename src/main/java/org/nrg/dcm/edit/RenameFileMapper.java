/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.text.MessageFormat;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class RenameFileMapper implements FileMapper {
    private final String format;
    
    public RenameFileMapper(final String format) {
	this.format = format;
    }
    
    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.FileMapper#map(java.io.File)
     */
    public File map(final File original) {
	final File dir = original.getParentFile();
	final String name = MessageFormat.format(format,
		new String[]{original.getName()});
	return new File(dir, name);
    }
}
