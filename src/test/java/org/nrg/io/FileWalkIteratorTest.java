/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.io;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class FileWalkIteratorTest extends TestCase {

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#FileWalkIterator(java.io.File)}.
     */
    public void testFileWalkIteratorFile() {
	final File root = new File(System.getProperty("test.root", System.getProperty("user.dir")));
	final Iterator i = new FileWalkIterator(root);
	i.hasNext();
    }

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#FileWalkIterator(java.util.Iterator)}.
     */
    public void testFileWalkIteratorIterator() {
	final Iterator ri = Arrays.asList(File.listRoots()).iterator();
	final Iterator i = new FileWalkIterator(ri);
	i.hasNext();
    }

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#hasNext()}.
     */
    public void testHasNext() {
	final File root = new File(System.getProperty("test.root", System.getProperty("user.dir")));
	final Iterator i = new FileWalkIterator(root);
	while (i.hasNext()) {
	    assertTrue(i.hasNext());
	    i.next();
	}
	assertFalse(i.hasNext());
    }

    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#next()}.
     */
    public void testNext() throws IOException {
	final File newDir = new File("target/test/FileWalkIterator_testNext");
	newDir.mkdirs();
	final File d1 = new File(newDir, "d1");
	d1.mkdir();
	final File f1 = new File(newDir, "f1");
	final File f2 = new File(d1, "f2");
	final Set files = new HashSet();
	files.add(f1.getCanonicalFile());
	files.add(f2.getCanonicalFile());
	try {
	    makeTestFile(f1);
	    makeTestFile(f2);
	    final Iterator i = new FileWalkIterator(newDir);
	    while (i.hasNext()) {
		final File f = (File)i.next();
		assertTrue(f.isFile());
		files.remove(f.getCanonicalFile());
		System.out.println("removing " + f);
	    }
	    assertTrue(files.isEmpty());
	} finally {
	    f1.delete();
	    f2.delete();
	    d1.delete();
	    newDir.delete();
	}
    }

    private void makeTestFile(final File f) throws IOException {
	final FileOutputStream fos = new FileOutputStream(f);
	try {
	    fos.write(new byte[]{0, 0, 0, 0});
	} finally {
	    fos.close();
	}
    }
    
    /**
     * Test method for {@link org.nrg.io.FileWalkIterator#remove()}.
     */
    public void testRemove() throws IOException {
	final File newDir = new File("target/test/FileWalkIterator_testRemove");
	newDir.mkdirs();
	final File toDelete = new File(newDir, "delete_me");
	final File toKeep = new File(newDir, "not_me");
	try {
	    makeTestFile(toDelete);
	    makeTestFile(toKeep);
	    assertTrue(toDelete.isFile());
	    assertTrue(toKeep.isFile());
	    int nRemoved = 0;
	    final Iterator i = new FileWalkIterator(newDir);
	    while (i.hasNext()) {
		final File f = (File)i.next();
		if (f.getName().equals(toDelete.getName())) {
		    i.remove();
		    nRemoved++;
		}
	    }
	    assertEquals(1, nRemoved);
	    assertFalse(toDelete.isFile());
	    assertTrue(toKeep.isFile());
	} finally {
	    toDelete.delete();
	    toKeep.delete();
	    newDir.delete();
	    new File("target/test").delete();
	    new File("target").delete();
	}
    }
}