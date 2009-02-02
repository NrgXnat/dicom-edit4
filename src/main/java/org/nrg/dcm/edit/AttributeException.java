/*
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public abstract class AttributeException extends Exception {
    private final static long serialVersionUID = 1L;
    
    AttributeException(final String s) { super(s); }
}
