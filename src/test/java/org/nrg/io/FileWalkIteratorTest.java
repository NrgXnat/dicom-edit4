/*
 * DicomBrowser: org.nrg.io.FileWalkIteratorTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.io;

import org.junit.Assert;
import org.junit.Test;
import org.nrg.util.EditProgressMonitor;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
@SuppressWarnings("ResultOfMethodCallIgnored")
public class FileWalkIteratorTest {

    /**
     * Test method for {@link FileWalkIterator#FileWalkIterator(File, EditProgressMonitor)}.
     */
    @Test
    public void testFileWalkIteratorFile() {
        final File           root = new File(System.getProperty("test.root", System.getProperty("user.dir")));
        final Iterator<File> i    = new FileWalkIterator(root, null);
        i.hasNext();
    }

    /**
     * Test method for {@link FileWalkIterator#FileWalkIterator(Iterator, EditProgressMonitor)}.
     */
    @Test
    public void testFileWalkIteratorIterator() {
        final Iterator<File> ri = Arrays.asList(File.listRoots()).iterator();
        final Iterator<File> i  = new FileWalkIterator(ri, null);
        i.hasNext();
    }

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#hasNext()}.
     */
    @Test
    public void testHasNext() {
        final File           root = new File(System.getProperty("test.root", System.getProperty("user.dir")));
        final Iterator<File> i    = new FileWalkIterator(root, null);
        while (i.hasNext()) {
            Assert.assertNotNull(i.next());
        }
        try {
            i.next();
            Assert.fail("hasNext() returned false incorrectly");
        } catch (NoSuchElementException expected) {
        }
    }

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#next()}.
     */
    @Test
    public void testNext() throws IOException {
        final File newDir = new File("target/test/FileWalkIterator_testNext");
        newDir.mkdirs();
        final File d1 = new File(newDir, "d1");
        d1.mkdir();
        final File      f1    = new File(newDir, "f1");
        final File      f2    = new File(d1, "f2");
        final Set<File> files = new HashSet<>();
        files.add(f1);
        files.add(f2);
        try {
            makeTestFile(f1);
            makeTestFile(f2);
            final Iterator<File> i = new FileWalkIterator(newDir, null);
            while (i.hasNext()) {
                final File f = i.next();
                Assert.assertTrue(f.isFile());
                files.remove(f);
            }
            Assert.assertTrue(files.isEmpty());
        } finally {
            f1.delete();
            f2.delete();
            d1.delete();
            newDir.delete();
        }
    }

    private void makeTestFile(final File f) throws IOException {
        try (final FileOutputStream fos = new FileOutputStream(f)) {
            fos.write(new byte[]{0, 0, 0, 0});
        }
    }

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#remove()}.
     */
    @Test
    public void testRemove() throws IOException {
        final File newDir = new File("target/test/FileWalkIterator_testRemove");
        newDir.mkdirs();
        final File toDelete = new File(newDir, "delete_me");
        final File toKeep   = new File(newDir, "not_me");
        try {
            makeTestFile(toDelete);
            makeTestFile(toKeep);
            Assert.assertTrue(toDelete.isFile());
            Assert.assertTrue(toKeep.isFile());
            int                  nRemoved = 0;
            final Iterator<File> i        = new FileWalkIterator(newDir, null);
            while (i.hasNext()) {
                final File f = i.next();
                if (f.getName().equals(toDelete.getName())) {
                    i.remove();
                    nRemoved++;
                }
            }
            Assert.assertEquals(1, nRemoved);
            Assert.assertFalse(toDelete.isFile());
            Assert.assertTrue(toKeep.isFile());
        } finally {
            toDelete.delete();
            toKeep.delete();
            newDir.delete();
            new File("target/test").delete();
            new File("target").delete();
        }
    }
}