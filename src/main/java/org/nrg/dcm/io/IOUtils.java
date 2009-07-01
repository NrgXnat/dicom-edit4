/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.data.UID;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class IOUtils {
    private IOUtils() {}	// prevent instantiation

    /**
     * Returns the Transfer Syntax UID for the given DicomObject
     * @param o DicomObject
     * @return Transfer Syntax UID
     */
    public static final String getTransferSyntaxUID(final DicomObject o) {
      final String ts = o.getString(Tag.TransferSyntaxUID);
      // Default TS UID is Implicit VR LE (PS 3.5, Section 10)
      return null == ts ? UID.ImplicitVRLittleEndian : ts;
    }
}
