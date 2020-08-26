/*
 * DicomBrowser: org.nrg.util.GraphUtilsTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.util;

import org.junit.Assert;
import org.junit.Test;
import org.nrg.util.GraphUtils.CyclicGraphException;

import java.util.*;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class GraphUtilsTest {
    private <T> List<T> asMutableList(final T... items) {
        return new ArrayList<>(Arrays.asList(items));
    }

    /**
     * Test method for {@link org.nrg.util.GraphUtils#topologicalSort(java.util.Map)}.
     */
    @Test
    public void testTopologicalSort() {
        final Map m1 = new LinkedHashMap();
        m1.put("A", Collections.EMPTY_LIST);
        m1.put("B", Collections.EMPTY_LIST);
        m1.put("C", Collections.EMPTY_LIST);
        final List s1 = GraphUtils.topologicalSort(m1);
        Assert.assertEquals(3, s1.size());
        Assert.assertTrue(s1.contains("A"));
        Assert.assertTrue(s1.contains("B"));
        Assert.assertTrue(s1.contains("C"));

        final Map m2 = new LinkedHashMap();
        m2.put("A", Collections.EMPTY_LIST);
        m2.put("B", asMutableList("A"));
        m2.put("C", asMutableList("B"));
        final List s2 = GraphUtils.topologicalSort(m2);
        Assert.assertEquals(3, s2.size());
        Assert.assertEquals("A", s2.get(0));
        Assert.assertEquals("B", s2.get(1));
        Assert.assertEquals("C", s2.get(2));

        final Map m3 = new LinkedHashMap();
        m3.put("A", Collections.EMPTY_LIST);
        m3.put("B", Collections.EMPTY_LIST);
        m3.put("C", asMutableList("A", "B"));
        m3.put("D", asMutableList("C"));
        final List s3 = GraphUtils.topologicalSort(m3);
        Assert.assertEquals(4, s3.size());
        Assert.assertTrue("A".equals(s3.get(0)) || "B".equals(s3.get(0)));
        Assert.assertTrue("B".equals(s3.get(1)) || "A".equals(s3.get(1)));
        Assert.assertEquals("C", s3.get(2));
        Assert.assertEquals("D", s3.get(3));

        final Map m4 = new LinkedHashMap();
        m4.put("A", Collections.EMPTY_LIST);
        m4.put("B", asMutableList("A"));
        m4.put("C", asMutableList("B", "D"));
        m4.put("D", asMutableList("C"));
        try {
            GraphUtils.topologicalSort(m4);
            Assert.fail("Expected CyclicGraphException");
        } catch (CyclicGraphException e) {
            final List sorted = (List) e.getPartialResult();
            Assert.assertEquals(2, sorted.size());
            Assert.assertEquals("A", sorted.get(0));
            Assert.assertEquals("B", sorted.get(1));
        }
    }
}
