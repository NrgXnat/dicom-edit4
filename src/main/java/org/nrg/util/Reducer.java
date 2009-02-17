/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

import java.util.Collection;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Reducer {
    public Object reduce(final Collection source) throws Exception;
}
