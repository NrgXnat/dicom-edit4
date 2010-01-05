/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit.gen.util;

import java.net.URL;


/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class UIDRootServerException extends InvalidUIDRootException {
    private final static long serialVersionUID = 1L;

    public UIDRootServerException(final URL server, final Throwable cause) {
        super("Unable to contact UID root server " + server, cause);
    }
}