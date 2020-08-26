/*
 * DicomBrowser: org.nrg.util.IHttpClient
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.util;

import java.io.IOException;
import java.net.URL;

public interface IHttpClient {
	String request(URL url) throws IOException;
}
