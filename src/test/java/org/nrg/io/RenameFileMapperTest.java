/*
 * Copyright (c) 2009 Washington University
 */
package org.nrg.io;

import org.junit.Assert;
import org.junit.Test;

import java.io.File;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public class RenameFileMapperTest {
    /**
     * Test method for {@link org.nrg.io.RenameFileMapper#apply(java.io.File)}.
     */
    @Test
    public void testMap() {
        final File f1 = new RenameFileMapper("{0}").apply(new File("foo/bar"));
        Assert.assertEquals("foo" + File.separator + "bar", f1.getPath());

        final File f2 = new RenameFileMapper("a{0}b").apply(new File("baz/yak.bar"));
        Assert.assertEquals("baz" + File.separator + "ayak.barb", f2.getPath());
    }
}
