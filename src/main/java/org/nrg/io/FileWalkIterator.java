/**
 * Copyright (c) 2009-2010 Washington University
 */
package org.nrg.io;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class FileWalkIterator implements Iterator {
    private final static RuntimeException NEXT_NOT_CALLED = new IllegalStateException("next() not called");
    private final static Iterator EMPTY_ITERATOR = Collections.EMPTY_LIST.iterator();
    private final Logger logger = LoggerFactory.getLogger(FileWalkIterator.class);
    private final List queue = new LinkedList();
    private final Iterator input;
    private Object current = NEXT_NOT_CALLED;
    private int count;

    public FileWalkIterator(final Iterator i) {
	input = i;
	count = 0;
    }
    
    public FileWalkIterator(final File root) {
	this(EMPTY_ITERATOR);
	queue.add(root);
    }

    public FileWalkIterator(final Collection i) {
	this(i.iterator());
    }

    private synchronized void prepareQueue() {
	while (true) {
	    if (queue.isEmpty()) {
		if (input.hasNext()) {
		    queue.add(input.next());
		} else {
		    // no more elements available
		    return;
		}
	    }
	    assert !queue.isEmpty();

	    final File top = (File)queue.get(0);
	    if (top.isDirectory()) {
		queue.remove(0);

		final File[] contents = top.listFiles();
		for (int i = 0; i < contents.length; i++) {
		    try {
			// This canonical/absolute dance is intended to prevent us
			// from following symbolic links to directories.
			// Yes, it's a kludge.
			final File cf = contents[i].getCanonicalFile();
			if (cf.isDirectory()) {
			    if (cf.getPath().equalsIgnoreCase(contents[i].getAbsolutePath())) {
				queue.add(cf);
			    } else {
				logger.info("Skipping possible symbolic link " + cf);
			    }
			} else {
			    queue.add(cf);
			}
		    } catch (IOException e) {
			logger.error("Unable to determine canonical path", e);
		    }
		}
	    } else {
		// top queue element is a file
		return;
	    }
	}
    }


    /* (non-Javadoc)
     * @see java.util.Iterator#hasNext()
     */
    public boolean hasNext() {
	prepareQueue();
	return !queue.isEmpty();
    }

    /* (non-Javadoc)
     * @see java.util.Iterator#next()
     */
    public Object next() {
	prepareQueue();
	if (queue.isEmpty()) {
	    throw new NoSuchElementException();
	} else {
	    count++;
	    return current = queue.remove(0);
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
	    f.delete();
	}
    }
    
    public int getCount() {
	return count;
    }
}
