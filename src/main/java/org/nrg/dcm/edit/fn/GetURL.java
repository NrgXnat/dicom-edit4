package org.nrg.dcm.edit.fn;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;
import org.nrg.util.HttpClient;
import org.nrg.util.IHttpClient;

public class GetURL implements ScriptFunction {
	public static final String name = "getURL";

	public Value apply(List args) throws ScriptEvaluationException {
		final URL url = getURL(args.get(0));
		return new Value() {
			public Set getVariables() {
				return Collections.EMPTY_SET;
			}

			public Set getTags() {
				return Collections.EMPTY_SET;
			}

			public String on(DicomObject o) throws ScriptEvaluationException {
				return request(url);
			}

			public String on(Map m) throws ScriptEvaluationException {
				return request(url);
			}
		};
	}

	private URL getURL(Object arg) throws ScriptEvaluationException {
		try {
			return new URL((String) arg);
		} catch (MalformedURLException e) {
			throw new ScriptEvaluationException("Improper URL, " + arg);
		}
	}

	private String request(final URL url) throws ScriptEvaluationException {
		try {
			String response = getHttpClient().request(url);
			if (response == null) {
				throw new ScriptEvaluationException("Empty response from external webservice, " + url);
			}
			return response.trim();
		} catch (IOException e) {
			throw new ScriptEvaluationException("Error connecting to external webservice, " + url, e);
		}
	}

	// expose as protected so test case can override the implementation
	protected IHttpClient getHttpClient() {
		return new HttpClient();
	}
}
