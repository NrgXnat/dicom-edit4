/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

import java.util.Collection;
import java.util.Iterator;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
@Deprecated
public final class MapperIterator implements Iterator {
    private static final Object UNINITIALIZED = new Object();
    private static final Mapper unity = Mapper.Unity.getInstance();
    
    private final Iterator i;
    private final Mapper m;
    private Object original = UNINITIALIZED;
    
    public MapperIterator(final Iterator i, final Mapper m) {
	this.i = i;
	this.m = null == m ? unity : m;
    }
    
    public MapperIterator(final Iterator i) { this(i, null); }
    
    public MapperIterator(final Collection iterable, final Mapper m) {
	this(iterable.iterator(), m);
    }
    
    public MapperIterator(final Collection i) { this(i, null); }
    
    
    /* (non-Javadoc)
     * @see java.util.Iterator#hasNext()
     */
    public boolean hasNext() { return i.hasNext(); }

    /* (non-Javadoc)
     * @see java.util.Iterator#next()
     */
    public Object next() {
	try {
	    return m.map(original = i.next());
	} catch (RuntimeException e) {
	    throw e;
	} catch (Exception e) {
	    throw new RuntimeException(e);
	}
    }
    
    /**
     * Returns the original object underlying the current mapped value
     * @return original Object
     * @throws IllegalStateException if next() has not yet been called
     */
    public Object getOriginal() {
	if (UNINITIALIZED == original) {
	    throw new IllegalStateException("must call next() before getOriginal()");
	}
	return original;
    }

    
    /* (non-Javadoc)
     * @see java.util.Iterator#remove()
     */
    public void remove() { i.remove(); }
}
