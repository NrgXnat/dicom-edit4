/*
 * DicomBrowser: org.nrg.dcm.io.TransferCapabilityExtractor
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.io;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.SetMultimap;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.net.TransferCapability;
import org.nrg.dcm.DicomUtils;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public final class TransferCapabilityExtractor {
    private TransferCapabilityExtractor() {
    }

    public static TransferCapability[] getTransferCapabilities(final Iterator<File> files, final String role) {
        final SetMultimap<String, String> tcElements = LinkedHashMultimap.create();
        while (files.hasNext()) {
            final File f = files.next();
            try {
                final DicomObject o = DicomUtils.read(f, Tag.SOPClassUID);
                tcElements.put(o.getString(Tag.SOPClassUID), DicomUtils.getTransferSyntaxUID(o));
            } catch (IOException ignored) {
            }
        }

        return getTransferCapabilities(tcElements, role);
    }

    public static TransferCapability[] getTransferCapabilities(final Iterable<File> files, final String role) {
        return getTransferCapabilities(files.iterator(), role);
    }

    private static final TransferCapability[] EMPTY_TC_ARRAY     = new TransferCapability[0];
    private static final String[]             EMPTY_STRING_ARRAY = new String[0];

    /**
     * Generates an array of TransferCapability from a SetMultimap of SOP -> transfer syntax
     *
     * @param sopToTS Map : SOP class UID (String) -> Collection of Transfer Syntax (String)
     * @param role    "SCP" or "SCU"
     *
     * @return array of TransferCapabilities
     */
    public static TransferCapability[] getTransferCapabilities(final SetMultimap<String, String> sopToTS, final String role) {
        final List<TransferCapability> tcs = new ArrayList<>(sopToTS.size());
        for (final String sop : sopToTS.keySet()) {
            final Set<String> tsuids = sopToTS.get(sop).stream().filter(Objects::nonNull).collect(Collectors.toSet());
            if (!tsuids.isEmpty()) {
                tcs.add(new TransferCapability(sop, tsuids.toArray(EMPTY_STRING_ARRAY), role));
            }
        }
        return tcs.toArray(EMPTY_TC_ARRAY);
    }
}
