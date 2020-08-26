/*
 * DicomBrowser: org.nrg.dcm.edit.ValueEqualsConstraintTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.dcm4che2.data.BasicDicomObject;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.data.VR;
import org.junit.Assert;
import org.junit.Test;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class ValueEqualsConstraintTest {
    /**
     * Test method for {@link org.nrg.dcm.edit.AbstractValueConstraint#matches(org.dcm4che2.data.DicomObject)}.
     */
    @Test
    public void testMatchesDicomObject() throws ScriptEvaluationException {
        final DicomObject o1 = new BasicDicomObject();
        o1.putString(Tag.StudyDescription, VR.LO, "foo");
        
        final DicomObject o2 = new BasicDicomObject();
        o2.putString(Tag.StudyDescription, VR.LO, "bar");
        
        final Value studyDesc = new SingleTagValue(Tag.StudyDescription);
        final ConstraintMatch m1 = new ValueEqualsConstraint(studyDesc, new ConstantValue("foo"));
        Assert.assertTrue(m1.matches(o1));
        Assert.assertFalse(m1.matches(o2));
        
        final ConstraintMatch m2 = new ValueEqualsConstraint(new ConstantValue("bar"), studyDesc);
        Assert.assertFalse(m2.matches(o1));
        Assert.assertTrue(m2.matches(o2));
        
        final Value patientName = new SingleTagValue(Tag.PatientName);
        final Value nullVal = new ConstantValue(null);
        
        final ConstraintMatch m3 = new ValueEqualsConstraint(studyDesc, nullVal);
        Assert.assertFalse(m3.matches(o1));
        final ConstraintMatch m4 = new ValueEqualsConstraint(patientName, nullVal);
        Assert.assertTrue(m4.matches(o1));
        
        final ConstraintMatch m5 = new ValueEqualsConstraint(patientName, new ConstantValue(""));
        Assert.assertFalse(m5.matches(o1));
    }
}
