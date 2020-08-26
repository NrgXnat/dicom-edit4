/*
 * DicomBrowser: org.nrg.dcm.edit.fn.UrlEncodeTest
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

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UrlEncodeTest {
    private static final DicomObject nobj = null;
    private static final Value v0 = new ConstantValue("no-change-needed");
    private static final List<Value> v0l = Collections.singletonList(v0);
    private static final Value v1 = new ConstantValue("has space");
    private static final List<Value> v1l = Collections.singletonList(v1);
    private static final Value v2 = new ConstantValue("lots of $%^@! characters");
    private static final List<Value> v2l = Collections.singletonList(v2);

    @Test
    public void testApplyNoArgs() {
        final UrlEncode u = new UrlEncode();
        try {
            u.apply(new ArrayList<>());
            Assert.fail("expected ScriptEvaluationException for empty arguments list");
        } catch (ScriptEvaluationException ok) {}
    }
    
    @Test
    public void testApply() throws ScriptEvaluationException, UnsupportedEncodingException {
        final UrlEncode u = new UrlEncode();
        Assert.assertEquals("no-change-needed", u.apply(v0l).on(nobj));
        Assert.assertEquals("has+space", u.apply(v1l).on(nobj));
        Assert.assertEquals("lots+of+%24%25%5E%40%21+characters", u.apply(v2l).on(nobj));
        Assert.assertEquals(v2.on(nobj), URLDecoder.decode(u.apply(v2l).on(nobj), "UTF-8"));
    }
}
