/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.edit.FileMapper;
import org.nrg.util.Reducer;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class DicomFileObjectToMappedFileReducer implements Reducer {
    private final FileMapper fileMapper;
    
    /**
     * Saves each given DicomObject o with associated File f to some File f'
     * determined by a provided FileMapper operating on the original File f.
     * The Iterable argument to reduce() should have as its first element
     * the original File f, and has its second element the DicomObject o.
     */
    public DicomFileObjectToMappedFileReducer(final FileMapper fileMapper) {
	this.fileMapper = fileMapper;
    }

    /* (non-Javadoc)
     * @see org.nrg.util.Reducer#reduce(java.lang.Iterable)
     */
    public Object reduce(final Iterable source) throws Exception {
	final Iterator i = source.iterator();
	final File f = (File)i.next();
	final DicomObject o = (DicomObject)i.next();
	
	final File out = fileMapper.map(f);
	final FileOutputStream fos = new FileOutputStream(out);
	try {
	    final DicomOutputStream dos = new DicomOutputStream(fos);
	    try {
		dos.writeDicomFile(o);
		return out;
	    } finally {
		dos.close();
	    }
	} finally {
	    fos.close();
	}
    }
}
