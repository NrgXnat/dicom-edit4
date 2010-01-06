/**
 * Copyright (c) 2008 Washington University
 */
package org.nrg.dcm.edit.gen;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.prefs.Preferences;

import org.dcm4che2.data.DicomObject;
import org.json.JSONException;
import org.nrg.dcm.edit.DicomUtils;
import org.nrg.dcm.edit.ValueGenerator;
import org.nrg.dcm.edit.gen.util.InvalidUIDRootException;
import org.nrg.dcm.edit.gen.util.UIDRequester;
import org.nrg.dcm.edit.gen.util.UIDRootServerException;

/**
 * Generates fresh UIDs based on a specified root.
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public final class UIDGenerator implements ValueGenerator {
	public final static String name = "UID";

	private final static URL NRG_UID_ROOT_SERVER;
	static {
		try {
			NRG_UID_ROOT_SERVER = new URL("http://nrg.wustl.edu/UIDGen");
		} catch (MalformedURLException e) {
			throw new RuntimeException(e);
		}
	}
	private final static String LAST_FRAG_PREF = "last.frag";
	private final static Preferences PREFS = Preferences.systemNodeForPackage(UIDRequester.class);
	private final static String UID_ROOT_PREF = "uid.root";

	private final Preferences uidFragPrefs;
	private final String root;
	private int lastFrag;


	public UIDGenerator() throws InvalidUIDRootException {
		this(PREFS, UID_ROOT_PREF, null, null);
	}


	public UIDGenerator(final Preferences prefs, final String uidRootPref)
	throws InvalidUIDRootException {
		this(prefs, uidRootPref, null, null);
	}

	/**
	 * @param prefs User preferences object
	 * @param uidRootPref Name of user preference containing UID root
	 * @param uidRootProperty UID root, or null if preference should be used
	 * @param newRootServer URL of web service that provides a UID root
	 * @throws InvalidUIDRootException
	 */
	public UIDGenerator(final Preferences prefs, final String uidRootPref,
			final String specUIDRoot, final URL newRootServer)
	throws InvalidUIDRootException {
		final String defaultRoot = prefs.get(uidRootPref, null);
		if (null == specUIDRoot) {
			if (null == defaultRoot) {
				final URL rootServer = null == newRootServer ? NRG_UID_ROOT_SERVER : newRootServer;
				String reqRoot;
				try {
					reqRoot = new UIDRequester(rootServer).getUID();
				} catch (IOException e) {
					throw new UIDRootServerException(rootServer, e);
				} catch (JSONException e) {
					throw new UIDRootServerException(rootServer, e);
				}
				if (null == reqRoot) {
					throw new UIDRootServerException(rootServer, null);
				} else {
					prefs.put(uidRootPref, reqRoot);
				}
				root = reqRoot + ".";
			} else {
				root = defaultRoot + ".";
			}
		} else {
			root = specUIDRoot + ".";
		}

		if (null == root || !DicomUtils.isValidUID(root + "0")) {
			throw new InvalidUIDRootException(root);
		}

		uidFragPrefs = prefs.node(root);
		lastFrag = uidFragPrefs.getInt(LAST_FRAG_PREF, -1);
	}

	private final int getNextFrag() {
		uidFragPrefs.putInt(LAST_FRAG_PREF, ++lastFrag);
		return lastFrag;
	}

	private String nextUID() {
		return root + getNextFrag();
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.ValueGenerator#valueFor(org.dcm4che2.data.DicomObject, java.lang.String, java.util.List)
	 */
	public String valueFor(final DicomObject o, final String old, final List params) {
		return nextUID();
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.nrg.dcm.edit.ValueGenerator#valueFor(java.util.Map, java.lang.String, java.util.List)
	 */
	public String valueFor(final Map m, final String old, final List params) {
		return nextUID();
	}
}
