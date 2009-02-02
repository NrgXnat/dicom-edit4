/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.io.IOException;

import org.dcm4che2.io.DicomInputStream;
import org.nrg.util.Mapper;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class DicomFileMapper implements Mapper {
    private static DicomFileMapper m = null;
    
    private DicomFileMapper() {}
    
    public static DicomFileMapper getInstance() {
	return null == m ? m = new DicomFileMapper() : m;
    }
    
    /* (non-Javadoc)
     * @see org.nrg.util.Mapper#map(java.lang.Object)
     */
    public Object map(final Object o) throws IOException {
	final DicomInputStream din = new DicomInputStream((File)o);
	try {
	    return din.getDicomObject();
	} finally {
	    din.close();
	}
    }
}
