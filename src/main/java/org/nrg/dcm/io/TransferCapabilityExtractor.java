/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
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

    private final static TransferCapability[] TC_ARRAY = new TransferCapability[0];
    private final static String[] STRING_ARRAY = new String[0];
    
    public static TransferCapability[] getTransferCapabilities(final Iterator files, final String role) {
	final Map tcElements = new LinkedHashMap();
	while (files.hasNext()) {
	    final File f = (File)files.next();
	    assert Tag.TransferSyntaxUID < Tag.SOPClassUID;
	    try {
		final DicomObject o = DicomUtils.read(f, Tag.SOPClassUID);
		final String sopClassUID = o.getString(Tag.SOPClassUID);
		if (!tcElements.containsKey(sopClassUID)) {
		    tcElements.put(sopClassUID, new LinkedHashSet());
		}
		((Collection)tcElements.get(sopClassUID)).add(DicomUtils.getTransferSyntaxUID(o));
	    } catch (IOException skip) {
	    } catch (DicomObjectException skip) {}
	}
	
	final List tcs = new ArrayList();
	for (final Iterator mei = tcElements.entrySet().iterator(); mei.hasNext(); ) {
	    final Map.Entry me = (Map.Entry)mei.next();
	    tcs.add(new TransferCapability((String)me.getKey(),
		    (String[])((Collection)me.getValue()).toArray(STRING_ARRAY),
		    role));
	}
	return (TransferCapability[])tcs.toArray(TC_ARRAY);
    }
}
