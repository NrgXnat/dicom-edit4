/**
 * $Id: UIDRequester.java,v 1.3 2008/04/02 22:21:05 karchie Exp $
 * Copyright (c) 2008 Washington University
 */
package org.nrg.dcm.edit.gen.util;

import java.io.IOException;
import java.net.URL;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.nrg.dcm.edit.DicomUtils;
import org.nrg.util.HttpClient;


/**
 * Requests a UID from a remote web service using JSON encoding.
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public class UIDRequester {
    private final static String UID_KEY = "UID";
    private final Logger logger = Logger.getLogger(UIDRequester.class);

    private final URL server;
    private String uid = null;

    public UIDRequester(final URL server) {
	this.server = server;
    }

    public String getUID() throws IOException,JSONException {
	if (null == uid) {
		String text = new HttpClient().request(server);

	    final JSONObject jso = new JSONObject(new JSONTokener(text.toString()));
	    final String o = jso.getString(UID_KEY);
	    logger.debug("retrieved UID root " + o);
	    uid = DicomUtils.isValidUID(o) ? o : null;	// TODO: should throw exception?
	}
	return uid;
    }
}
