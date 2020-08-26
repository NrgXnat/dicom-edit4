/*
 * DicomBrowser: org.nrg.dcm.edit.fn.UppercaseTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit.fn;

import org.dcm4che2.data.DicomObject;
import org.junit.Assert;
import org.junit.Test;
import org.nrg.dcm.edit.ConstantValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.Value;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class UppercaseTest {
    private static final DicomObject nobj = null;
    private static final Value vfoo = new ConstantValue("foo");
    private static final Value vBar = new ConstantValue("Bar");
    private static final Value v1bAzbang = new ConstantValue("1bAz!");

    /**
     * Test method for {@link org.nrg.dcm.edit.fn.Uppercase#apply(java.util.List)}.
     */
    @Test
    public void testApplyNoArgs() {
        final Uppercase u = new Uppercase();
        try {
            u.apply(new ArrayList<>());
            Assert.fail("expected ScriptEvaluationException for empty arguments list");
        } catch (ScriptEvaluationException ok) {}
    }

    /**
     * Test method for {@link org.nrg.dcm.edit.fn.Uppercase#apply(java.util.List)}.
     */
    @Test
    public void testApply() throws ScriptEvaluationException {
        final Uppercase u = new Uppercase();
        Assert.assertEquals("FOO", u.apply(Collections.singletonList(vfoo)).on(nobj));
        Assert.assertEquals("BAR", u.apply(Collections.singletonList(vBar)).on(nobj));
        Assert.assertEquals("1BAZ!", u.apply(Collections.singletonList(v1bAzbang)).on(nobj));
    }
}
