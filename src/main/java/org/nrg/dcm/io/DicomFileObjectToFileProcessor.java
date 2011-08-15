/**
 * Copyright (c) 2009,2011 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.edit.DicomFileObjectProcessor;
import org.nrg.io.FileMapper;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class DicomFileObjectToFileProcessor implements DicomFileObjectProcessor {
    private final FileMapper fileMapper;

    /**
     * Saves each given DicomObject o with associated File f to some File f'
     * determined by a provided FileMapper operating on the original File f.
     * The Iterable argument to reduce() should have as its first element
     * the original File f, and has its second element the DicomObject o.
     */
    public DicomFileObjectToFileProcessor(final FileMapper fileMapper) {
        this.fileMapper = fileMapper;
    }

    public Object process(final File f, final DicomObject o) throws IOException {
        final File out = fileMapper.apply(f);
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
