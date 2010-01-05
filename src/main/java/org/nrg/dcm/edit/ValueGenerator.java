/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.List;

public interface ValueGenerator {
	String valueFor(String old, List values);
}