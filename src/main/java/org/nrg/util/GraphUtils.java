/**
 * Copyright 2009 Washington University
 */
package org.nrg.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class GraphUtils {
    private GraphUtils() {}	// prevent instantiation
        
    /**
     * Indicates that an algorithm that requires a directed acyclic graph (DAG)
     * was instead provided a cyclic graph.
     * @author Kevin A. Archie <karchie@npg.wustl.edu>
     *
     */
    public static class CyclicGraphException extends IllegalArgumentException {
	private static final long serialVersionUID = 1L;
	private final Object partial;
	
	CyclicGraphException(final String msg, final Object partial) {
	    super(msg);
	    this.partial = partial;
	}
	
	CyclicGraphException(final Object partial) {
	    super();
	    this.partial = partial;
	}
	
	/**
	 * Retrieves partial result from algorithm, if one is available.
	 * @return partial result (type determined by throwing algorithm)
	 */
	public Object getPartialResult() { return partial; }
    }
    

    /**
     * Use Kahn's algorithm for topological sort
     * @param graph Map X -> Collection<X> ; each entry maps from a node to its incoming edges
     * @return topologically sorted X
     * @throws CyclicGraphException if graph is cyclic
     */
    public static List topologicalSort(final Map graph) throws CyclicGraphException {
	final Map g = new LinkedHashMap(graph);
	final List sorted = new ArrayList(g.size());
	
	// Extract all nodes with no incoming edges
	final Set s = new LinkedHashSet();
	for (final Iterator i = graph.entrySet().iterator(); i.hasNext(); ) {
	    final Map.Entry me = (Map.Entry)i.next();
	    if (((Collection)me.getValue()).isEmpty()) {
		final Object n = me.getKey();
		s.add(n);
		g.remove(n);
	    }
	}
	
	while (!s.isEmpty()) {
	    final Object n = s.iterator().next();
	    s.remove(n);
	    sorted.add(n);
	    for (final Iterator i = g.entrySet().iterator(); i.hasNext(); ) {
		final Map.Entry me = (Map.Entry)i.next();
		final Collection incoming = (Collection)me.getValue();
		incoming.remove(n);
		if (incoming.isEmpty()) {
		    s.add(me.getKey());
		    i.remove();
		}
	    }
	}
	
	if (g.isEmpty()) {
	    return sorted;
	} else {
	    throw new CyclicGraphException("some nodes are in cyclic graph: " + g.keySet(), sorted);
	}
    }
}
