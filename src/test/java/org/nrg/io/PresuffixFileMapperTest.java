/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.io;

import java.io.File;

import org.nrg.io.FileMapper;
import org.nrg.io.PresuffixFileMapper;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class PresuffixFileMapperTest extends TestCase {

    /**
     * Test method for {@link org.nrg.io.PresuffixFileMapper#map(java.io.File)}.
     */
    public void testMap() {
	final FileMapper m = new PresuffixFileMapper("-mod");
	final File f1 = m.map(new File("foo"));
	assertEquals("foo-mod", f1.getName());
	final File f2 = m.map(new File("bar/baz.dat"));
	assertEquals("bar" + File.separator + "baz-mod.dat", f2.getPath());
    }
}
