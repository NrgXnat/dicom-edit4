/*
 * Copyright (c) 2010,2011 Washington University
 */
package org.nrg.dcm.edit.fn;

import junit.framework.TestCase;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.nrg.dcm.DicomUtils;
import org.nrg.dcm.edit.*;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class MatchTest extends TestCase {
    private static final File                 DATA_FOLDER  = new File("src/test/resources/dicom");
    private static final File                 TEST_DICOM_4 = new File(DATA_FOLDER, "1.MR.head_DHead.4.1.20061214.091206.156000.1632817982.dcm.gz");
    private static final Map<Integer, String> context      = Collections.emptyMap();

    /**
     * Test method for {@link \Match#apply(java.util.List)}.
     */
    public void testApply() throws ScriptEvaluationException, IOException {
        final ScriptFunction match = new Match();
        assertEquals("v00", match.apply(Arrays.asList(new ConstantValue("s01_v00_mr1"), new ConstantValue(".*_(v[0-9]+)_.*"), new IntegerValue("1"))).on(context));

        assertEquals("s01_v00_mr1", match.apply(Arrays.asList(new ConstantValue("s01_v00_mr1"), new ConstantValue(".*_(v[0-9]+)_.*"), new IntegerValue("0"))).on(context));

        assertNull(match.apply(Arrays.asList(new ConstantValue("s01+v00+mr1"), new ConstantValue(".*_(v[0-9]+)_.*"), new IntegerValue("1"))).on(context));

        final DicomObject dicomObject = DicomUtils.read(TEST_DICOM_4);
        assertEquals("ID", match.apply(Arrays.asList(new SingleTagValue(Tag.PatientID), new ConstantValue("Sample (\\w+)"), new IntegerValue("1"))).on(dicomObject));
    }

    public void testApplyNullValue() throws ScriptEvaluationException {
        final ScriptFunction match = new Match();
        assertNull(match.apply(Arrays.asList(new ConstantValue(null), new ConstantValue(".*_(v[0-9]+)_.*"), new IntegerValue("0"))).on(context));
    }
}
