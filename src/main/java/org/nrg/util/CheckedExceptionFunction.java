/*
 * DicomBrowser: org.nrg.util.CheckedExceptionFunction
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.util;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public interface CheckedExceptionFunction<K,V,E extends Exception> {
    V apply(K k) throws E;
}
