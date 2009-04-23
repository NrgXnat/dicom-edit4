/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class ScriptReferencedVariable implements Variable {
    private final String name;
    private String value = null;
    private Value initValue = null;
    
    public ScriptReferencedVariable(final String name) {
	this.name = name;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Variable#getInitialValue()
     */
    public Value getInitialValue() { return initValue; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Variable#getName()
     */
    public String getName() { return name; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Variable#getValue()
     */
    public String getValue() { return value; }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Variable#setInitialValue(org.nrg.dcm.edit.Value)
     */
    public void setInitialValue(final Value value)
	    throws MultipleInitializationException {
	if (null == initValue) {
	    initValue = value;
	} else {
	    throw new MultipleInitializationException(this, value);
	}

    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Variable#setValue(java.lang.String)
     */
    public void setValue(final String value) { this.value = value; }
}
