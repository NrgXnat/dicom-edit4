/*
 * DicomEdit: org.nrg.io.RenameFileMapper
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.io;

import java.io.File;
import java.text.MessageFormat;

import com.google.common.base.Function;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class RenameFileMapper implements Function<File,File> {
    private final String format;

    public RenameFileMapper(final String format) {
        this.format = format;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.FileMapper#map(java.io.File)
     */
    public File apply(final File original) {
        final File dir = original.getParentFile();
        final String name = MessageFormat.format(format,
                new Object[]{original.getName()});
        return new File(dir, name);
    }
}
