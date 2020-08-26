/*
 * DicomBrowser: org.nrg.dcm.edit.AbstractOperation
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
@Slf4j
public abstract class AbstractOperation implements Operation, Cloneable {
    private final String name;

    protected AbstractOperation(final String name) {
        this.name = name;
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getName()
     */
    public String getName() { return name; }
    
    public Operation clone() throws CloneNotSupportedException {return (Operation) super.clone();}

    protected String represent(final TagPattern pattern, final Value value) {
        return getName() + " " + pattern + " := " + represent(value);
    }

    protected String represent(final Value value) {
        try {
            return value.on(new HashMap<>());
        } catch (ScriptEvaluationException e) {
            return value.toString();
        }
    }
}
