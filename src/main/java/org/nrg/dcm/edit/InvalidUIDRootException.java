/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class InvalidUIDRootException extends Exception {
    private final static long serialVersionUID = 1L;

    InvalidUIDRootException(final String root) {
        super("Invalid UID root: " + root);
    }

    InvalidUIDRootException(final String message, final Throwable cause) {
        super(message, cause);
    }
}