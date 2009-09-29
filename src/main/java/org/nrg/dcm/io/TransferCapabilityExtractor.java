/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.net.TransferCapability;
import org.nrg.dcm.edit.DicomUtils;
import org.nrg.dcm.edit.DicomUtils.DicomObjectException;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class TransferCapabilityExtractor {
	private TransferCapabilityExtractor() {}

	private final static String[] STRING_ARRAY = new String[0];

	public static TransferCapability[] getTransferCapabilities(final Iterator files, final String role) {
		final Map tcElements = new LinkedHashMap();
		while (files.hasNext()) {
			final File f = (File)files.next();
			assert Tag.TransferSyntaxUID < Tag.SOPClassUID;
			try {
				final DicomObject o = DicomUtils.read(f, Tag.SOPClassUID);
				final String tsUID = DicomUtils.getTransferSyntaxUID(o);
				final String sopClassUID = o.getString(Tag.SOPClassUID);
				final Collection sops = (Collection)tcElements.get(tsUID);
				if (null == sops) {
					tcElements.put(tsUID, new LinkedHashSet(Collections.singleton(sopClassUID)));
				} else {
					sops.add(sopClassUID);
				}
			} catch (IOException skip) {
			} catch (DicomObjectException skip) {}
		}

		return getTransferCapabilities(tcElements, role);
	}

	public static TransferCapability[] getTransferCapabilities(final Collection files, final String role) {
		return getTransferCapabilities(files.iterator(), role);
	}
	
	/**
	 * 
	 * @param tsToSOP Map : Transfer Syntax (String) -> Collection of SOP class UIDs (String)
	 * @param role "SCP" or "SCU"
	 * @return array of TransferCapabilities
	 */
	public static TransferCapability[] getTransferCapabilities(final Map tsToSOP, final String role) {
		final TransferCapability[] tcs = new TransferCapability[tsToSOP.size()];
		final Iterator mei = tsToSOP.entrySet().iterator();
		for (int i = 0; i < tcs.length; i++) {
			final Map.Entry me = (Map.Entry)mei.next();
			final String transferSyntax = (String)me.getKey();
			final String[] sopClassUIDs = (String[])((Collection)me.getValue()).toArray(STRING_ARRAY);
			tcs[i] = new TransferCapability(transferSyntax, sopClassUIDs, role);
		}
		return tcs;
	}
}
