/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
	private final static TransferCapability[] TRANSFER_CAPABILITY_ARRAY = new TransferCapability[0];

	public static TransferCapability[] getTransferCapabilities(final Iterator files, final String role) {
		final Map tcElements = new LinkedHashMap();
		while (files.hasNext()) {
			final File f = (File)files.next();
			assert Tag.TransferSyntaxUID < Tag.SOPClassUID;
			try {
				final DicomObject o = DicomUtils.read(f, Tag.SOPClassUID);
				final String tsUID = DicomUtils.getTransferSyntaxUID(o);
				final String sopClassUID = o.getString(Tag.SOPClassUID);
				final Collection ts = (Collection)tcElements.get(sopClassUID);
				if (null == ts) {
					tcElements.put(sopClassUID, new LinkedHashSet(Collections.singleton(tsUID)));
				} else {
					ts.add(tsUID);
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
	 * @param tsToSOP Map : SOP class UID (String) -> Collection of Transfer Syntax (String)
	 * @param role "SCP" or "SCU"
	 * @return array of TransferCapabilities
	 */
	public static TransferCapability[] getTransferCapabilities(final Map sopToTS, final String role) {
		final List tcs = new ArrayList(sopToTS.size());
		for (final Iterator mei = sopToTS.entrySet().iterator(); mei.hasNext(); ) {
			final Map.Entry me = (Map.Entry)mei.next();
			final String sopClassUID = (String)me.getKey();
			if (null != sopClassUID) {
				final Set tsuids = new LinkedHashSet((Collection)me.getValue());
				tsuids.remove(null);
				if (!tsuids.isEmpty()) {
					tcs.add(new TransferCapability(sopClassUID,
							(String[])tsuids.toArray(STRING_ARRAY),
							role));
				}
			}
		}
		return (TransferCapability[])tcs.toArray(TRANSFER_CAPABILITY_ARRAY);
	}
}
