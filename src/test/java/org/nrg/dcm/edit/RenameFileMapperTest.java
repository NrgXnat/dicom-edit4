/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class RenameFileMapperTest extends TestCase {

    /**
     * Test method for {@link org.nrg.dcm.edit.RenameFileMapper#map(java.io.File)}.
     */
    public void testMap() {
	final File f1 = new RenameFileMapper("{0}").map(new File("foo/bar"));
	assertEquals("foo" + File.separator + "bar", f1.getPath());
	
	final File f2 = new RenameFileMapper("a{0}b").map(new File("baz/yak.bar"));
	assertEquals("baz" + File.separator + "ayak.barb", f2.getPath());
    }
}
