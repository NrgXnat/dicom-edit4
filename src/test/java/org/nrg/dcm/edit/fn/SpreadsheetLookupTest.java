/**
 * Copyright (c) 2012 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.util.Arrays;
import java.util.Collections;

import org.nrg.dcm.edit.ConstantValue;
import org.nrg.dcm.edit.IntegerValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.Value;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class SpreadsheetLookupTest extends TestCase {

    /**
     * Test method for {@link org.nrg.dcm.edit.fn.SpreadsheetLookup#apply(java.util.List)}.
     */
    public void testApply() throws ScriptEvaluationException {
        final SpreadsheetLookup fn = new SpreadsheetLookup();
        final ConstantValue ss = new ConstantValue("src/test/resources/excel-spreadsheet.xlsx");
        final ConstantValue a = new ConstantValue("A");

        final Value a1 = fn.apply(Arrays.asList(ss, a));
        assertEquals("Aardvark", a1.on(Collections.<Integer,String>emptyMap()));
    }

    public void testApplyWithKeyColumn() throws ScriptEvaluationException {
        final SpreadsheetLookup fn = new SpreadsheetLookup();
        final Value ss = new ConstantValue("src/test/resources/excel-spreadsheet.xlsx");
        final Value a = new ConstantValue("Apple");

        final Value a1 = fn.apply(Arrays.asList(ss, a, new IntegerValue(2)));
        assertEquals("Aardvark", a1.on(Collections.<Integer,String>emptyMap())); 
    }

    public void testApplyWithKeyValueColumns() throws ScriptEvaluationException {
        final SpreadsheetLookup fn = new SpreadsheetLookup();
        final Value ss = new ConstantValue("src/test/resources/excel-spreadsheet.xlsx");
        final Value a = new ConstantValue("Apple");

        final Value a1 = fn.apply(Arrays.asList(ss, a, new IntegerValue(2), new IntegerValue(0)));
        assertEquals("A", a1.on(Collections.<Integer,String>emptyMap())); 
        
        final Value a2 = fn.apply(Arrays.asList(ss, a, new IntegerValue(2), new IntegerValue(2)));
        assertEquals("Apple", a2.on(Collections.<Integer,String>emptyMap()));
    }
}
