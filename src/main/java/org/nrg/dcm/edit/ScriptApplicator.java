/**
 * Copyright 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.edit.DicomUtils.DicomObjectException;
import org.nrg.io.FileMapper;
import org.nrg.io.PresuffixFileMapper;
import org.nrg.util.GraphUtils;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class ScriptApplicator {
    private final Logger logger = Logger.getLogger(ScriptApplicator.class);
    private final StatementList statements;
    private final EditDCMCup parser;

    public ScriptApplicator(final InputStream script)
    throws IOException,InvalidUIDRootException {
	if (null == script) {
	    statements = new StatementArrayList();
	    parser = null;
	} else {
	    final EditDCMLex scanner = new EditDCMLex(script);
	    parser = new EditDCMCup(scanner);
	    parser.setGenerator("UID", new UIDGenerator());
	    try {
		statements = (StatementList)(parser.parse().value);
	    } catch (IOException e) {
		throw e;
	    } catch (RuntimeException e) {
		throw e;
	    } catch (Exception e) {
		throw new RuntimeException(e);
	    }
	    logger.trace(statements);
	}
    }

    public ScriptApplicator() {
	statements = new StatementArrayList();
	parser = null;
    }


    public Variable getVariable(final String label) {
	return parser.getVariable(label);
    }

    public Map getVariables() {
	return parser.getVariables();
    }

    public List getSortedVariables(final Collection excluding) {
	final Map graph = new LinkedHashMap();
	for (final Iterator i = parser.getVariables().values().iterator(); i.hasNext(); ) {
	    final Variable v = (Variable)i.next();
	    if (!excluding.contains(v)) {
		final Value iv = v.getInitialValue();
		final Collection dependencies = new ArrayList();
		if (null != iv) {
			for (final Iterator di = iv.getVariables().iterator(); di.hasNext(); ) {
				final Variable dv = (Variable)di.next();
				if (!excluding.contains(dv.getName())) {
					dependencies.add(dv);
				}
			}
		}
		graph.put(v, dependencies);
	    }
	}
	return GraphUtils.topologicalSort(graph);
    }


    public List getSortedVariables(final String[] excluding) {
	return getSortedVariables(Arrays.asList(excluding));
    }

    public List getSortedVariables() {
	return this.getSortedVariables(Collections.EMPTY_LIST);
    }


    public DicomObject apply(final File f, final DicomObject o)
    throws AttributeException {
	final List actions = statements.getActions(f, o);
	// In order to ensure the semantics of multiple matching operations
	// (i.e., that the first match applies), we apply the operations
	// in reverse order.
	Collections.reverse(actions);
	for (final Iterator i = actions.iterator(); i.hasNext(); ) {
	    ((Action)i.next()).apply();
	}
	return o;
    }


    public DicomObject apply(final File f)
    throws IOException,AttributeException,DicomObjectException {
	return apply(f, DicomUtils.read(f));
    }


    /**
     * @param args
     */
    public static void main(final String args[]) throws Exception {
	final InputStream in;
	if (0 == args.length || "".equals(args[0])) {
	    in = System.in;
	} else {
	    in = new FileInputStream(args[0]);
	}
	final ScriptApplicator applicator;
	try {
	    applicator = new ScriptApplicator(in);
	} finally {
	    in.close();
	}

	final FileMapper mapper = new PresuffixFileMapper("-mod");

	for (int i = 1; i < args.length; i++) {
	    final File f = new File(args[i]);
	    final DicomOutputStream out = new DicomOutputStream(new FileOutputStream(mapper.map(f)));
	    try {
		out.writeDicomFile(applicator.apply(f));
	    } finally {
		out.close();
	    }
	}
    }
}
