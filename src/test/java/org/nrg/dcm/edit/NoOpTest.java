/*
 * Copyright (c) 2012 Washington University
 */
package org.nrg.dcm.edit;

import org.dcm4che2.data.BasicDicomObject;
import org.dcm4che2.data.Tag;
import org.junit.Assert;
import org.junit.Test;

import java.util.Collections;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class NoOpTest {
    /**
     * Test method for {@link org.nrg.dcm.edit.NoOp#makeAction(org.dcm4che2.data.DicomObject)}.
     */
    @Test
    public void testMakeAction() throws AttributeException,ScriptEvaluationException {
        final Operation noop = new NoOp();
        final Action noa = noop.makeAction(new BasicDicomObject());
        noa.apply();    // TODO: make this a mock and verify zero interactions
    }

    /**
     * Test method for {@link org.nrg.dcm.edit.NoOp#apply(java.util.Map)}.
     */
    @Test
    public void testApply() throws ScriptEvaluationException {
        final Operation noop = new NoOp();
        Assert.assertNull(noop.apply(Collections.singletonMap(Tag.StudyInstanceUID, "1.2.3.4")));
    }
}
