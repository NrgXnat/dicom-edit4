/**
 * Copyright 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.edit.DicomUtils.DicomObjectException;
import org.nrg.io.FileMapper;
import org.nrg.io.PresuffixFileMapper;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class ScriptApplicator {
    private final Statement statement;
    private final EditDCMCup parser;

    public ScriptApplicator(final InputStream script)
    throws IOException,InvalidUIDRootException {
	if (null == script) {
	    statement = null;
	    parser = null;
	} else {
	    final EditDCMLex scanner = new EditDCMLex(script);
	    parser = new EditDCMCup(scanner);
	    parser.setGenerator("UID", new UIDGenerator());
	    try {
		statement = (Statement)(parser.parse().value);
	    } catch (IOException e) {
		throw e;
	    } catch (RuntimeException e) {
		throw e;
	    } catch (Exception e) {
		throw new RuntimeException(e);
	    }
	}
    }
    
    public ScriptApplicator() {
	statement = null;
	parser = null;
    }
    
    
    public Variable getVariable(final String label) {
	return parser.getVariable(label);
    }
    
    public Map getVariables() {
	return parser.getVariables();
    }


    public DicomObject apply(final File f, final DicomObject o)
    throws AttributeException {
	if (null == statement) {
	    return o;
	}
	final Collection actions = statement.getActions(f, o);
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
