/*
 * DicomBrowser: org.nrg.dcm.edit.fn.HashUIDTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import static org.junit.Assert.assertNotEquals;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.data.UID;
import org.dcm4che2.util.UIDUtils;
import org.junit.Assert;
import org.junit.Test;
import org.nrg.dcm.DicomUtils;
import org.nrg.dcm.edit.ConstantValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.SingleTagValue;
import org.nrg.dcm.edit.Value;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class HashUIDTest {
    @Test
    public void testApplyValidity() throws ScriptEvaluationException {
        final Value  v    = new ConstantValue("foo");
        final Value  uidv = new HashUID().apply(Collections.singletonList(v));
        final String uid  = uidv.on(EMPTY_MAP);
        Assert.assertTrue(UIDUtils.isValidUID(uid));
        Assert.assertTrue(uid.startsWith("2.25."));
    }

    @Test
    public void testApplyReproducibility() throws ScriptEvaluationException {
        final Value  v1    = new ConstantValue("bar");
        final Value  v2    = new ConstantValue("bar");
        final Value  uidv1 = new HashUID().apply(Collections.singletonList(v1));
        final Value  uidv2 = new HashUID().apply(Collections.singletonList(v2));
        final String uid1  = uidv1.on(EMPTY_MAP);
        final String uid2  = uidv2.on(EMPTY_MAP);
        Assert.assertEquals(uid1, uid2);
    }

    @Test
    public void testApplyUniqueness() {
        final List<? extends Value> values = Arrays.asList(new ConstantValue(UID.MRImageStorage), new ConstantValue(UID.CTImageStorage), new ConstantValue(UID.ExplicitVRBigEndian), new ConstantValue(UID.JPEG2000));
        final List<String> uids = values.stream().map(value -> {
            try {
                return new HashUID().apply(Collections.singletonList(value)).on(EMPTY_MAP);
            } catch (ScriptEvaluationException e) {
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList());
        Assert.assertEquals(values.size(), uids.size());
        Assert.assertEquals(uids.size(), new LinkedHashSet<>(uids).size());
    }

    @Test
    public void testApplyToEmptyString() throws ScriptEvaluationException {
        final Value  v    = new ConstantValue("");
        final Value  uidv = new HashUID().apply(Collections.singletonList(v));
        final String uid  = uidv.on(EMPTY_MAP);
        Assert.assertTrue(UIDUtils.isValidUID(uid));
        Assert.assertTrue(uid.startsWith("2.25."));
    }

    @Test
    public void testApplyToDicomObject() throws IOException, ScriptEvaluationException {
        final DicomObject o     = DicomUtils.read(TEST_DICOM);
        final Value       v1    = new SingleTagValue(Tag.StudyInstanceUID);
        final Value       v2    = new SingleTagValue(Tag.SeriesInstanceUID);
        final Value       v3    = new SingleTagValue(Tag.SOPInstanceUID);
        final Value       uidv1 = new HashUID().apply(Collections.singletonList(v1));
        final Value       uidv2 = new HashUID().apply(Collections.singletonList(v2));
        final Value       uidv3 = new HashUID().apply(Collections.singletonList(v3));
        final String      uid1  = uidv1.on(o);
        final String      uid2  = uidv2.on(o);
        final String      uid3  = uidv3.on(o);
        Assert.assertTrue(UIDUtils.isValidUID(uid1));
        Assert.assertTrue(UIDUtils.isValidUID(uid2));
        Assert.assertTrue(UIDUtils.isValidUID(uid3));
        assertNotEquals(uid1, uid2);
        assertNotEquals(uid2, uid3);
        assertNotEquals(uid3, uid1);
    }

    @Test
    public void testApplyToNullValue() throws ScriptEvaluationException {
        final Value v    = new ConstantValue(null);
        final Value uidv = new HashUID().apply(Collections.singletonList(v));
        Assert.assertNotNull(uidv);
        final String uid = uidv.on(EMPTY_MAP);
        Assert.assertNull(uid);
    }

    private static final File                 DATA_FOLDER = new File("src/test/resources/dicom");
    private static final File                 TEST_DICOM  = new File(DATA_FOLDER, "1.MR.head_DHead.4.1.20061214.091206.156000.1632817982.dcm.gz");
    private static final Map<Integer, String> EMPTY_MAP   = Collections.emptyMap();
}
