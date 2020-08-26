/*
 * DicomBrowser: org.nrg.dcm.edit.TagPatternTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.dcm4che2.data.DicomObject;
import org.junit.Assert;
import org.junit.Test;
import org.nrg.dcm.DicomUtils;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class TagPatternTest {
    private static final File DATA_FOLDER  = new File("src/test/resources/dicom");
    private static final File TEST_DICOM_4 = new File(DATA_FOLDER, "1.MR.head_DHead.4.1.20061214.091206.156000.1632817982.dcm.gz");

    @Test
    public void testExact() {
        final TagPattern tp = new TagPattern(0x00100020);
        Assert.assertTrue(tp.apply(0x00100020));
        Assert.assertFalse(tp.apply(0x00100000));
        Assert.assertFalse(tp.apply(0x00000020));
    }

    @Test
    public void testApplyInt() throws ScriptEvaluationException {
        final TagPattern tp1 = new TagPattern("XXX#,XXXX");
        Assert.assertTrue(tp1.apply(0x00010000));
        Assert.assertTrue(tp1.apply(0x00010001));
        Assert.assertFalse(tp1.apply(0x00000000));
        Assert.assertFalse(tp1.apply(0x00000001));

        final TagPattern tp2 = new TagPattern("001@,XXXX");
        Assert.assertTrue(tp2.apply(0x00101234));
        Assert.assertTrue(tp2.apply(0x00120000));
        Assert.assertTrue(tp2.apply(0x0014ffff));
        Assert.assertTrue(tp2.apply(0x0016fffe));
        Assert.assertTrue(tp2.apply(0x001e0101));
        Assert.assertFalse(tp2.apply(0x00110000));
        Assert.assertFalse(tp2.apply(0x10101234));
        Assert.assertFalse(tp2.apply(0x00200000));

        final TagPattern tp3 = new TagPattern("FFFC,FFFC");
        Assert.assertTrue(tp3.apply(0xfffcfffc));
    }

    @Test
    public void testApplyToNullInt() throws ScriptEvaluationException {
        final TagPattern tp = new TagPattern("1234,5678");
        Assert.assertFalse(tp.apply((Integer) null));
    }

    @Test
    public void testApplyDicomObject() throws ScriptEvaluationException, IOException {
        final DicomObject o   = DicomUtils.read(TEST_DICOM_4);
        final TagPattern  tp1 = new TagPattern("0010,0020");    // extant tag
        Assert.assertEquals(Collections.singletonList(0x00100020), tp1.apply(o));

        final TagPattern tp2 = new TagPattern("0010,0028");    // nonexistent tag
        Assert.assertEquals(Collections.singletonList(0x00100028), tp2.apply(o));

        final TagPattern tp3 = new TagPattern("0010,00@0");    // a few even tags
        Assert.assertEquals(Arrays.asList(0x00100020, 0x00100040), tp3.apply(o));

        final TagPattern tp4 = new TagPattern("0010,00#0");    // a few odd tags
        Assert.assertEquals(Arrays.asList(0x00100010, 0x00100030), tp4.apply(o));

    }

    @Test
    public void testGetTopTag() throws ScriptEvaluationException {
        final TagPattern tp1 = new TagPattern("0010,0020");    // exact tag
        Assert.assertEquals(0x00100020, tp1.getTopTag());
        final TagPattern tp2 = new TagPattern("0010,00@0");    // even tag
        Assert.assertEquals(0x001000e0, tp2.getTopTag());
        final TagPattern tp3 = new TagPattern("0010,00#0");    // odd tag
        Assert.assertEquals(0x001000f0, tp3.getTopTag());
        final TagPattern tp4 = new TagPattern("00X0,00#0");    // any+even tag
        Assert.assertEquals(0x00f000f0, tp4.getTopTag());
    }
}
