/**
 * Copyright (c) 2008-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.HashMap;
import java.util.Map;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public final class GeneratedAssignment extends AbstractOperation {
    public interface Generator {
	public String valueFor(final String old);
    }

    public final static class NoGeneratorDefined extends RuntimeException {
	private final static long serialVersionUID = 1L;
	
	public NoGeneratorDefined(final String label) {
	    super("no generator defined for label " + label);
	}
    }

    public final static class Scope {
	private final Map generators = new HashMap();
	private final Map maps = new HashMap();

	public void setGenerator(final String label, final Generator generator) {
	    if (generators.containsKey(label)) {
		throw new IllegalArgumentException("redefining generator for label " + label);
	    }
	    generators.put(label, generator);
	    maps.put(label, new HashMap());
	}

	public String getValue(final String label, final int tag, final String old) {
	    if (!generators.containsKey(label)) {
		throw new NoGeneratorDefined(label);
	    }
	    assert maps.containsKey(label);
	    final Map attrMap = (Map)maps.get(label);

	    final Integer tagi = new Integer(tag);
	    final Integer oldi = new Integer(old);

	    if (!attrMap.containsKey(tagi)) {
		attrMap.put(tagi, new HashMap());
	    }
	    final Map valueMap = (Map)attrMap.get(tagi);
	    final String v = (String)valueMap.get(oldi);
	    if (null == v) {
		final String newv = ((Generator)generators.get(label)).valueFor(old);
		valueMap.put(old, newv);
		return newv;
	    } else {
		return v;
	    }
	}
    }

    private final Scope scope;
    private final String label;

    public GeneratedAssignment(final Scope scope, final int tag, final String label) {
	super(tag);
	this.scope = scope;
	this.label = label;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
     */
    public String apply(Map vals) {
	final int tag = getTag();
	return scope.getValue(label, tag, (String)vals.get(new Integer(tag)));
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return "Assign-NEW"; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
     */
    public Action makeAction(final DicomObject o) throws AttributeException {
	final int tag = getTag();
	return new AbstractAction(tag) {
	    public void apply() {
		final String v = o.getString(tag);  // TODO: arguably should be smarter about various VRs
		if (null != v) {
		    o.putString(tag, o.vrOf(tag), scope.getValue(label, tag, v));
		}
	    }
	};
    }
}
