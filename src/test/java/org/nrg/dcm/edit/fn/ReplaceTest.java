/*
 * DicomBrowser: org.nrg.dcm.edit.fn.ReplaceTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.junit.Assert;
import org.junit.Test;
import org.nrg.dcm.DicomUtils;
import org.nrg.dcm.edit.*;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class ReplaceTest {
    private static final File                 DATA_FOLDER  = new File("src/test/resources/dicom");
    private static final File                 TEST_DICOM_4 = new File(DATA_FOLDER, "1.MR.head_DHead.4.1.20061214.091206.156000.1632817982.dcm.gz");
    private static final Map<Integer, String> context      = Collections.emptyMap();
    private static final List<Value>          empty        = Collections.emptyList();
    private static final String               orig_str     = "fooxbarxbazxfooxfrob";
    private static final Value                original     = new ConstantValue(orig_str);

    @Test
    public void testApply() throws Exception {
        final ScriptFunction replace = new Replace();
        Assert.assertEquals("_xbarxbazx_xfrob", replace.apply(Arrays.asList(original, new ConstantValue("foo"), new ConstantValue("_"))).on(context));
        Assert.assertEquals(orig_str, replace.apply(Arrays.asList(original, new ConstantValue("none"), new ConstantValue("_"))).on(context));

        final DicomObject o4 = DicomUtils.read(TEST_DICOM_4);
        Assert.assertEquals("Sample*ID", replace.apply(Arrays.asList(new SingleTagValue(Tag.PatientID), new ConstantValue(" "), new ConstantValue("*"))).on(o4));
        Assert.assertEquals("Sample ID", replace.apply(Arrays.asList(new SingleTagValue(Tag.PatientID), new ConstantValue("*"), new ConstantValue("$"))).on(o4));
        Assert.assertEquals("MEDPC ID", replace.apply(Arrays.asList(new SingleTagValue(Tag.PatientID), new ConstantValue("Sample"), new SingleTagValue(Tag.StationName))).on(o4));

        try {
            replace.apply(Arrays.asList(original, new ConstantValue("x")));
            Assert.fail("Expected ScriptEvaluationException for replace[original, pre]");
        } catch (ScriptEvaluationException ok) {
        }

        try {
            replace.apply(Collections.singletonList(original));
            Assert.fail("Expected ScriptEvaluationException for replace[original]");
        } catch (ScriptEvaluationException ok) {
        }

        try {
            replace.apply(empty);
            Assert.fail("Expected ScriptEvaluationException for replace[]");
        } catch (ScriptEvaluationException ok) {
        }
    }
}
