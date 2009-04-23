/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public abstract class AbstractOperation implements Operation {
    private final String name;
    private final int tag;

    AbstractOperation(final String name, final int tag) {
	this.name = name;
	this.tag = tag;
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    final public String getName() { return name; }
    
    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getTag()
     */
    final public int getTag() { return tag; }
}
