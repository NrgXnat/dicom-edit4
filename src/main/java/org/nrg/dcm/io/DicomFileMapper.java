/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

import org.dcm4che2.io.DicomInputStream;
import org.nrg.util.Mapper;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class DicomFileMapper implements Mapper {
    private static final String GZIP_SUFFIX = ".gz";
    private static DicomFileMapper m = null;

    private DicomFileMapper() {}

    public static DicomFileMapper getInstance() {
	return null == m ? m = new DicomFileMapper() : m;
    }

    /* (non-Javadoc)
     * @see org.nrg.util.Mapper#map(java.lang.Object)
     */
    public Object map(final Object o) throws IOException {
	final File f = (File)o;
	final FileInputStream fin = new FileInputStream(f);
	try {
	    final InputStream in;
	    if (f.getName().endsWith(GZIP_SUFFIX)) {
		in = new GZIPInputStream(new FileInputStream(f));
	    } else {
		in = fin;
	    }
	    try {
		final BufferedInputStream bin = new BufferedInputStream(in);
		try {
		    final DicomInputStream din = new DicomInputStream(bin);
		    try {
			return din.readDicomObject();
		    } finally {
			din.close();
		    }
		} finally {
		    bin.close();
		}
	    } finally {
		in.close();
	    }
	} finally {
	    fin	.close();
	}
    }
}
