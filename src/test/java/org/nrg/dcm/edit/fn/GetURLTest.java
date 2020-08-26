/*
 * DicomBrowser: org.nrg.dcm.edit.fn.GetURLTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.dcm.edit.fn;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.nrg.dcm.edit.ConstantValue;
import org.nrg.dcm.edit.Value;
import org.nrg.util.IHttpClient;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GetURLTest {
	private FakeGetURL function;
	private Map<Integer,String> context;

	@Before
	public void setUp() {
		function = new FakeGetURL();
		context = new HashMap<>();
	}

	@Test
	public void testApply() throws Exception {
		function.response = "foobar";
		Value value = function.apply(Collections.singletonList(new ConstantValue("http://nrg.wustl.edu/something")));
		Assert.assertEquals("foobar", value.on(context));
	}

	@Test
	public void testApplyExtraWhitespace() throws Exception {
		function.response = "foobar \n\t";
		Value value = function.apply(Collections.singletonList(new ConstantValue("http://nrg.wustl.edu/something")));
		Assert.assertEquals("foobar", value.on(context));
	}

	private static class FakeGetURL extends GetURL {
		String response;

		protected IHttpClient getHttpClient() {
			return url -> response;
		}
	}
}
