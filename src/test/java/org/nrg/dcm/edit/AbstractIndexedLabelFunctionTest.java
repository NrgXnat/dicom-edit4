package org.nrg.dcm.edit;

import junit.framework.TestCase;
import org.dcm4che2.data.DicomObject;

import java.util.*;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class AbstractIndexedLabelFunctionTest extends TestCase {
    final class TestLabelFunction extends AbstractIndexedLabelFunction {
        private final Set<String> defined;

        public TestLabelFunction(final String... defined) {
            this.defined = new HashSet<>(Arrays.asList(defined));
        }

        public boolean isAvailable(final String label) {
            return !defined.contains(label);
        }
    }

    private List<Value> format(final String format) {
        return new ArrayList<Value>(Collections.singletonList(new ConstantValue(format)));
    }

    private final DicomObject o = null;

    public void testApply() throws ScriptEvaluationException {
        assertEquals("", new TestLabelFunction().apply(format("")).on(o));
        assertEquals("0", new TestLabelFunction().apply(format("#")).on(o));
        assertEquals("1", new TestLabelFunction("0").apply(format("#")).on(o));
        assertEquals("00", new TestLabelFunction().apply(format("##")).on(o));
        assertEquals("01", new TestLabelFunction("00").apply(format("##")).on(o));
        assertEquals("foo002bar", new TestLabelFunction("foo000bar", "foo001bar").apply(format("foo###bar")).on(o));
    }
}
