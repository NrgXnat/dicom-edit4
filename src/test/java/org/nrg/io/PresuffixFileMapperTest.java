/*
 * DicomBrowser: org.nrg.io.PresuffixFileMapperTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.io;

import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.util.function.Function;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class PresuffixFileMapperTest {

    /**
     * Test method for {@link org.nrg.io.PresuffixFileMapper#apply(java.io.File)}.
     */
    @Test
    public void testMap() {
        final Function<File,File> m  = new PresuffixFileMapper("-mod");
        final File                f1 = m.apply(new File("foo"));
        Assert.assertEquals("foo-mod", f1.getName());
        final File f2 = m.apply(new File("bar/baz.dat"));
        Assert.assertEquals("bar" + File.separator + "baz-mod.dat", f2.getPath());
    }
}
