/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.util;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class CanceledOperationException extends Exception {
    private static final long serialVersionUID = 1L;
    private Integer hashCode = null;

    /**
     * 
     */
    public CanceledOperationException() {
	this("operation canceled by user");
    }

    /**
     * @param message
     */
    public CanceledOperationException(final String message) {
	super(message);
    }

    /**
     * @param cause
     */
    public CanceledOperationException(final Throwable cause) {
	super(cause);
    }

    /**
     * @param message
     * @param cause
     */
    public CanceledOperationException(final String message, final Throwable cause) {
	super(message, cause);
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
	if (null == hashCode) {
	    int result = 17;
	    if (null != getMessage()) {
		result = 37 * result + getMessage().hashCode();
	    }
	    if (null != getCause()) {
		result = 37 * result + getCause().hashCode();
	    }
	    hashCode = new Integer(result);
	}
	return hashCode.intValue();
    }

    private static boolean equals(final Object o1, final Object o2) {
	if (null == o1) {
	    return null == o2;
	} else {
	    return o1.equals(o2);
	}
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(final Object o) {
	if (o instanceof CanceledOperationException) {
	    final Exception e = (Exception)o;
	    return equals(getMessage(), e.getMessage()) && equals(getCause(), e.getCause());
	} else {
	    return false;
	}
    }
}
