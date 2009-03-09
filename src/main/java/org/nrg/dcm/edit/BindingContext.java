/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.Map;


public class BindingContext {
    private final Map defined = new HashMap();

    final void bind(final String label, final Object value) throws AlreadyBoundLabelException {
	final String canonical = label.toLowerCase();
	if (defined.containsKey(canonical)) {
	    throw new AlreadyBoundLabelException(canonical);
	}
	defined.put(canonical, value);
    }

    final Object getValue(final String label) {
	final String canonical = label.toLowerCase();
	if (defined.containsKey(canonical)) {
	return defined.get(canonical);
	} else {
	    throw new UnboundLabelException(label);
	}
    }
    
    
    public static class UnboundLabelException extends RuntimeException {
	private final static long serialVersionUID = 1L;
	
	UnboundLabelException(final String s) {
	    super("Label not defined: " + s);
	}
    }
    
    public static class AlreadyBoundLabelException extends RuntimeException {
	private final static long serialVersionUID = 1L;
	
	AlreadyBoundLabelException(final String s) {
	    super("Label already bound: " + s);
	}
    }
}