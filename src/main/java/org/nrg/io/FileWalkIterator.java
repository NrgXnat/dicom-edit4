/**
 * Copyright (c) 2009-2011 Washington University
 */
package org.nrg.io;

import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;

import org.nrg.util.EditProgressMonitor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class FileWalkIterator implements Iterator {
    private final static RuntimeException NEXT_NOT_CALLED = new IllegalStateException("next() not called");
    private final static Iterator EMPTY_ITERATOR = Collections.EMPTY_LIST.iterator();
    private final static int PATHMAX = 2048;

    private final Logger logger = LoggerFactory.getLogger(FileWalkIterator.class);
    private final List files = new LinkedList(), dirs = new LinkedList();
    private final Iterator input;
    private Object current = NEXT_NOT_CALLED;
    private int count, known;
    private final EditProgressMonitor progress;

    public FileWalkIterator(final Iterator i, final EditProgressMonitor progress) {
        this.progress = progress;
        input = i;
        count = 0;
        if (null != progress) {
            progress.setMinimum(0);
            progress.setMaximum(known = i.hasNext() ? 1 : 0);
        }
    }

    public FileWalkIterator(final File root, final EditProgressMonitor progress) {
        this(EMPTY_ITERATOR, progress);
        (root.isDirectory() ? dirs : files).add(root);
        if (null != progress) {
            progress.setMaximum(known = 1);
        }
    }

    public FileWalkIterator(final Collection i, final EditProgressMonitor progress) {
        this(i.iterator(), progress);
    }

    private void prepareQueue() {
        while (files.isEmpty()) {
            if (dirs.isEmpty()) {
                if (input.hasNext()) {
                    final File f = (File)input.next();
                    if (f.isDirectory()) {
                        dirs.add(f);
                    } else {
                        files.add(f);
                        return;
                    }
                } else {
                    // no more elements available
                    return;
                }
            }
            assert files.isEmpty();
            assert !dirs.isEmpty();

            final File d = (File)dirs.remove(0);
            final File[] contents = d.listFiles();
            if (null == contents) {
                logger.info("directory {} returned null listing", d);
            } else {
                logger.debug("reading directory {}", d);
                if (null != progress) {
                    progress.setNote("reading contents of " + d.getPath());
                    progress.setMaximum(known += contents.length);
                }

                for (int i = 0; i < contents.length; i++) {
                    final File f = contents[i];
                    if (f.isDirectory()) {
                        if (f.getPath().length() > PATHMAX) {
                            logger.info("skipping deep directory {} to avoid symlink cycle", f);
                            count++;
                        } else {
                            dirs.add(f);
                        }
                    } else {
                        files.add(f);
                    }
                }
            }

            ++count;
            if (null != progress) {
                progress.setProgress(count);
            }
        }
    }

    /* (non-Javadoc)
     * @see java.util.Iterator#hasNext()
     */
    public boolean hasNext() {
        prepareQueue();
        return !files.isEmpty();
    }

    /* (non-Javadoc)
     * @see java.util.Iterator#next()
     */
    public Object next() {
        prepareQueue();
        if (files.isEmpty()) {
            throw new NoSuchElementException();
        } else {
            count++;
            if (null != progress) {
                progress.setProgress(count);
            }
            return current = files.remove(0);
        }
    }

    public File nextFile() {
        return (File)next();
    }

    /* (non-Javadoc)
     * @see java.util.Iterator#remove()
     */
    public void remove() {
        if (NEXT_NOT_CALLED == current) {
            throw NEXT_NOT_CALLED;
        } else {
            final File f = (File)current;
            assert !f.isDirectory();
            if (!f.delete()) {
                logger.debug("failed to delete {}", f);
            }
        }
    }

    public int getCount() {
        return count;
    }
}
