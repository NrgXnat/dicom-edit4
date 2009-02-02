/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Reducer {
    public Object reduce(final Iterable source) throws Exception;
}
