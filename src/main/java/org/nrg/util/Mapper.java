/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Mapper {
    public Object map(final Object o) throws Exception;
    
    public final class Unity implements Mapper {
	public Object map(final Object o) { return o; }
    }
}
