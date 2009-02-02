/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.regex.Pattern;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
final class DicomUtils {
    private DicomUtils() {}	// prevent instantiation

    public static String getString(final DicomObject o, final int tag)
    throws AttributeVRMismatchException {
	throw new UnsupportedOperationException();
    }


    private final static Pattern VALID_UID_PATTERN = Pattern.compile("(0|([1-9][0-9]*))(\\.(0|([1-9][0-9]*)))*");
    private final static int UID_MIN_LEN = 1;
    private final static int UID_MAX_LEN = 64;

    public static boolean isValidUID(final String uid) {
	if (null == uid) return false;
	final int len = uid.length();
	if (len < UID_MIN_LEN || UID_MAX_LEN < len) return false;
	return VALID_UID_PATTERN.matcher(uid).matches();
    }

}
