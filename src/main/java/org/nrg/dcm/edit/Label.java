/**
 * Copyright (c) 2008-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class Label {
    public static class AlreadyDefinedException extends RuntimeException {
	private final static long serialVersionUID = 1L;
	AlreadyDefinedException(final String s) {
	    super("Label already defined: " + s);
	}
    }

    public static class Table {
	private final Map defined = new HashMap();

	final Label add(final String s) throws AlreadyDefinedException {
	    final String canonical = s.toLowerCase();
	    if (defined.containsKey(canonical)) {
		throw new AlreadyDefinedException(canonical);
	    }
	    return (Label)defined.put(canonical, new Label(canonical));
	}

	final Label get(final String s) {
	    return (Label)defined.get(s.toLowerCase());
	}
    }

    private final String label;

    private Label(final String label) {
	this.label = label;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() { return label; }
}
