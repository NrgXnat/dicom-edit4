/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class Replace implements ScriptFunction {
    public static final String name = "replace";

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List args) throws ScriptEvaluationException {
	final Value original, pre, post;
	try {
	    final Iterator i = args.iterator();
	    original = (Value)i.next();
	    pre = (Value)i.next();
	    post = (Value)i.next();
	} catch (NoSuchElementException e) {
	    throw new ScriptEvaluationException(name
		    + " takes three arguments [original, pre, post]", e);
	}

	return new Value() {
	    /*
	     * (non-Javadoc)
	     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
	     */
	    public String on(final Map m) throws ScriptEvaluationException {
		return original.on(m).replace(pre.on(m), post.on(m));
	    }

	    /*
	     * (non-Javadoc)
	     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
	     */
	    public String on(final DicomObject o) throws ScriptEvaluationException {
		return original.on(o).replace(pre.on(o), post.on(o));
	    }

	    /*
	     * (non-Javadoc)
	     * @see org.nrg.dcm.edit.Value#getVariables()
	     */
	    public Set getVariables() {
		final Set variables = new LinkedHashSet();
		variables.addAll(original.getVariables());
		variables.addAll(pre.getVariables());
		variables.addAll(post.getVariables());
		return variables;
	    }

	    /*
	     * (non-Javadoc)
	     * @see org.nrg.dcm.edit.Value#getTags()
	     */
	    public Set getTags() {
		final Set tags = new LinkedHashSet();
		tags.addAll(original.getTags());
		tags.addAll(pre.getTags());
		tags.addAll(post.getTags());
		return tags;
	    }
	};
    }
}
