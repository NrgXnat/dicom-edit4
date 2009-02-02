/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class MapperUnityTest extends TestCase {

    /**
     * Test method for {@link org.nrg.util.Mapper.Unity#map(java.lang.Object)}.
     */
    public void testMap() {
	final Mapper.Unity unity = Mapper.Unity.getInstance();
	
	assertEquals(null, unity.map(null));
	assertEquals(unity, unity.map(unity));
    }
}
