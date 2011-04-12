/**
 * Copyright (c) 2009,2011 Washington University
 */
package org.nrg.dcm.io;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;

import org.dcm4che2.data.DicomObject;

import junit.framework.TestCase;

/**
 * This test requires the sample data available here: http://nrg.wustl.edu/projects/DICOM/sample1.zip
 * A copy of one file must be gzipped; see the definition of f1gz below.
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class DicomFileMapperTest extends TestCase {
    private static final File sampleDir = new File(System.getProperty("sample.data.dir"));
    private static final File f1 = new File(sampleDir, "1.MR.head_DHead.6.99.20061214.091206.156000.9673919791.dcm");
    private static final File f1gz = new File(sampleDir, "1.MR.head_DHead.6.99.20061214.091206.156000.9673919791.dcm.gz");

    private boolean didUnzip = false;

    public void setUp() throws IOException {
        if (!f1.isFile()) {
            final InputStream gzin = new GZIPInputStream(new FileInputStream(f1gz));
            try {
                final OutputStream out = new BufferedOutputStream(new FileOutputStream(f1));
                didUnzip = true;
                try {
                    final int bufSize = 2048;
                    final byte[] buf = new byte[bufSize];
                    int nRead;
                    while ((nRead = gzin.read(buf)) > 0) {
                        out.write(buf, 0, nRead);
                    }
                } finally {
                    out.close();
                }
            } finally {
                gzin.close();
            }
        }
    }

    public void tearDown() {
        if (didUnzip) {
            f1.delete();
        }
    }

    /**
     * Test method for {@link org.nrg.dcm.io.DicomFileMapper#getInstance()}.
     */
    public void testGetInstance() {
        final DicomFileMapper mapper = DicomFileMapper.getInstance();
        assertNotNull(mapper);
        assertEquals(mapper, DicomFileMapper.getInstance());
    }

    /**
     * Test method for {@link org.nrg.dcm.io.DicomFileMapper#map(java.lang.Object)}.
     */
    public void testMap() throws IOException {
        final DicomFileMapper mapper = DicomFileMapper.getInstance();
        try {
            mapper.map(new File("no/such/file"));
            fail("expected IOException not thrown");
        } catch (IOException expected) {}
        final Object o1 = mapper.map(f1);
        assertNotNull(o1);
        assertTrue(o1 instanceof DicomObject);
        final Object o1gz = mapper.map(f1gz);
        assertNotNull(o1gz);
        assertTrue(o1gz instanceof DicomObject);
    }
}
