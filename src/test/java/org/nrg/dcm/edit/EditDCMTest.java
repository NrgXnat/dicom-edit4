/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Iterator;

import org.antlr.runtime.ANTLRStringStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.tree.CommonTree;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class EditDCMTest extends TestCase {
	private static final String[] tests = {
			"-(0001,0001)\n",
			"foo := \"hello, world\"\n",
	};
	
	/**
	 * Test method for EditDCMLexer
	 * @throws Exception
	 */
	public void testLexer() throws Exception {
		for (int i = 0; i < tests.length; i++) {
			EditDCMLexer lexer = new EditDCMLexer(new ANTLRStringStream(tests[i]));
			CommonTokenStream tokens = new CommonTokenStream(lexer);

			EditDCMParser parser = new EditDCMParser(tokens);
			EditDCMParser.script_return r = parser.script();

			if (null == r) {
				System.out.println("not a tree");
			} else {
				System.out.println(((CommonTree)r.tree).toStringTree());
			}
		}
	}
}
