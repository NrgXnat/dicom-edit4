/**
 * Copyright (c) 2010,2011 Washington University
 */
package org.nrg.dcm.edit.gen;

import java.math.BigInteger;
import java.util.UUID;

import org.nrg.dcm.edit.DicomUtils;
import org.nrg.dcm.edit.ValueGenerator;

/**
 * Generates fresh UIDs by converting a randomly generated UUID to an OID as per ITU-T X.667
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public final class UIDGenerator implements ValueGenerator {
    public final static String name = "UID";
    public final static String root = "2.25.";

    public BigInteger unsigned(final long l) {
        if (l > 0) {
            return BigInteger.valueOf(l);
        } else {
            return BigInteger.valueOf(l & Long.MAX_VALUE).setBit(63);
        }
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.GeneratedAssignment.Generator#valueFor(java.lang.String, java.util.List)
     */
    public String valueFor(final String old, final Iterable<String> params) {
        final UUID uuid = UUID.randomUUID();
        final StringBuilder sb = new StringBuilder(root);
        sb.append(unsigned(uuid.getMostSignificantBits()).shiftLeft(64).add(unsigned(uuid.getLeastSignificantBits())));
        assert DicomUtils.isValidUID(sb);
        return sb.toString();
    }
}
