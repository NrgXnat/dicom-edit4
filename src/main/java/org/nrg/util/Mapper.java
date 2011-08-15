/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
@Deprecated
public interface Mapper {
    public Object map(final Object o) throws Exception;
    
    public final static class Unity implements Mapper {
	private static Unity instance = null;
	
	public static Unity getInstance() {
	    return null == instance ? instance = new Unity() : instance;
	}
	
	private Unity() {}
	
	public Object map(final Object o) { return o; }
    }
}
