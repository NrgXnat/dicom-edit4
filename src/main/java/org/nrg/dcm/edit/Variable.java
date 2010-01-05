/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Variable {
	String getDescription();
    String getName();
    Value getInitialValue();
    String getValue();
    boolean isHidden();
    void setDescription(String description);
    void setInitialValue(Value value) throws MultipleInitializationException;
    void setIsHidden(boolean isHidden);
    void setValue(String value);
 }
