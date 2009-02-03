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

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomInputStream;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.edit.UIDGenerator.InvalidUIDRootException;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class ScriptApplicator {
    private final Statement statement;

    public ScriptApplicator(final InputStream script)
    throws IOException,InvalidUIDRootException {
	statement = parse(script);
    }

    
    private static Statement parse(final InputStream in)
    throws IOException,InvalidUIDRootException {
	if (null == in) {
	    return null;
	} else {
	    final EditDCMLex scanner = new EditDCMLex(in);
	    final EditDCMCup parser = new EditDCMCup(scanner);
	    parser.setGenerator(scanner.getLabel("UID"), new UIDGenerator());
	    try {
		return (Statement)(parser.parse().value);
	    } catch (IOException e) {
		throw e;
	    } catch (RuntimeException e) {
		throw e;
	    } catch (Exception e) {
		throw new RuntimeException(e);
	    }
	}

    }

    
    public DicomObject apply(final File f, final DicomObject o)
    throws AttributeException {
	if (null == statement) return o;
	final Collection actions = statement.getActions(f, o);
	if (actions.isEmpty()) return o;
	for (final Iterator i = actions.iterator(); i.hasNext(); ) {
	    ((Action)i.next()).apply();
	}
	return o;
    }


    public DicomObject apply(final File f)
    throws IOException,AttributeException {
	final DicomInputStream in = new DicomInputStream(f);
	try {
	    return apply(f, in.readDicomObject());
	} finally {
	    in.close();
	}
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
