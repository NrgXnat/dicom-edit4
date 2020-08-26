/*
 * DicomBrowser: org.nrg.dcm.edit.AbstractIndexedLabelFunctionTest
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

import java.util.*;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class AbstractIndexedLabelFunctionTest {
    static final class TestLabelFunction extends AbstractIndexedLabelFunction {
        private final Set<String> defined;

        public TestLabelFunction(final String... defined) {
            this.defined = new HashSet<>(Arrays.asList(defined));
        }

        public boolean isAvailable(final String label) {
            return !defined.contains(label);
        }
    }

    private List<Value> format(final String format) {
        return new ArrayList<>(Collections.singletonList(new ConstantValue(format)));
    }

    private final DicomObject o = null;

    @SuppressWarnings("ConstantConditions")
    @Test
    public void testApply() throws ScriptEvaluationException {
        Assert.assertEquals("", new TestLabelFunction().apply(format("")).on(o));
        Assert.assertEquals("0", new TestLabelFunction().apply(format("#")).on(o));
        Assert.assertEquals("1", new TestLabelFunction("0").apply(format("#")).on(o));
        Assert.assertEquals("00", new TestLabelFunction().apply(format("##")).on(o));
        Assert.assertEquals("01", new TestLabelFunction("00").apply(format("##")).on(o));
        Assert.assertEquals("foo002bar", new TestLabelFunction("foo000bar", "foo001bar").apply(format("foo###bar")).on(o));
    }
}
