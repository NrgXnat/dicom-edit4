/**
 * Copyright (c) 2011 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.util.ArrayList;
import java.util.Collections;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.ConstantValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.Value;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public class LowercaseTest extends TestCase {
    private static final DicomObject nobj = null;
    private static final Value vFOO = new ConstantValue("FOO");
    private static final Value vBar = new ConstantValue("Bar");
    private static final Value v1bAzbang = new ConstantValue("1bAz!");

    /**
     * Test method for {@link org.nrg.dcm.edit.fn.Lowercase#apply(java.util.List)}.
     */
    public void testApplyNoArgs() {
        final Lowercase l = new Lowercase();
        try {
            l.apply(new ArrayList<Value>());
            fail("expected ScriptEvaluationException for empty arguments list");
        } catch (ScriptEvaluationException ok) {}
    }

    /**
     * Test method for {@link org.nrg.dcm.edit.fn.Lowercase#apply(java.util.List)}.
     */
    public void testApply() throws ScriptEvaluationException {
        final Lowercase l = new Lowercase();
        assertEquals("foo", l.apply(Collections.singletonList(vFOO)).on(nobj));
        assertEquals("bar", l.apply(Collections.singletonList(vBar)).on(nobj));
        assertEquals("1baz!", l.apply(Collections.singletonList(v1bAzbang)).on(nobj));
    }
}
