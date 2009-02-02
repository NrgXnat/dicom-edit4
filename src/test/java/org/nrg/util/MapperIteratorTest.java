/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class MapperIteratorTest extends TestCase {

    /**
     * Test method for {@link org.nrg.util.MapperIterator#hasNext()}.
     */
    public void testHasNext() {
	final MapperIterator mi = new MapperIterator(Arrays.asList(new String[]{"1", "2", "3"}),
		Mapper.Unity.getInstance());
	assertTrue(mi.hasNext());
	mi.next();
	assertTrue(mi.hasNext());
	mi.next();
	assertTrue(mi.hasNext());
	mi.next();
	assertFalse(mi.hasNext());
    }

    private final static class StrlenMapper implements Mapper {
	public Object map(final Object o) {
	    return new Integer(((String)o).length());
	}
    }
    
    /**
     * Test method for {@link org.nrg.util.MapperIterator#next()}.
     */
    public void testNext() {
	final MapperIterator mi = new MapperIterator(Arrays.asList(new String[]{
		"foobar", "baz", "yk", "and some more"
	}), new StrlenMapper());
	assertEquals(new Integer(6), mi.next());
	assertEquals(new Integer(3), mi.next());
	assertEquals(new Integer(2), mi.next());
	assertEquals(new Integer(13), mi.next());
	try {
	    mi.next();
	    fail("expected NoSuchElementException");
	} catch (NoSuchElementException ok) {}
    }

    /**
     * Test method for {@link org.nrg.util.MapperIterator#getOriginal()}.
     */
    public void testGetOriginal() {
	final MapperIterator mi = new MapperIterator(Arrays.asList(new String[]{
		"foobar", "baz", "yk", "and some more"
	}), new StrlenMapper());
	try {
	    mi.getOriginal();
	    fail("expected IllegalStateException");
	} catch (IllegalStateException ok) {}
	assertEquals(new Integer(6), mi.next());
	assertEquals("foobar", mi.getOriginal());
	assertEquals(new Integer(3), mi.next());
	assertEquals("baz", mi.getOriginal());
	assertEquals(new Integer(2), mi.next());
	assertEquals("yk", mi.getOriginal());
	assertEquals(new Integer(13), mi.next());
	assertEquals("and some more", mi.getOriginal());
    }

    /**
     * Test method for {@link org.nrg.util.MapperIterator#remove()}.
     */
    public void testRemove() {
	final Collection i1 = new LinkedList();
	i1.add("a");
	i1.add("b");
	i1.add("c");
	
	// Mutable Iterable; remove works
	final MapperIterator mi1 = new MapperIterator(i1, Mapper.Unity.getInstance());
	mi1.next();
	mi1.next();
	mi1.remove();
	mi1.next();
	assertFalse(mi1.hasNext());
	assertTrue(i1.contains("a"));
	assertFalse(i1.contains("b"));
	assertTrue(i1.contains("c"));
	assertEquals(2, i1.size());
	
	// Immutable Iterable
	final MapperIterator mi2 = new MapperIterator(Collections.singletonList("a"),
		Mapper.Unity.getInstance());
	mi2.next();
	try {
	    mi2.remove();
	    fail("Expected UnsupportedOperationException");
	} catch (UnsupportedOperationException ok) {}
    }
}
