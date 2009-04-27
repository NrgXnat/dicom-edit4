/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Variable {
    String getName();
    Value getInitialValue();
    void setInitialValue(Value value) throws MultipleInitializationException;
    void setValue(String value);
    String getValue();
}
