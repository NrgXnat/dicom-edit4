/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomInputStream;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class StatementArrayList implements StatementList {
    private final List statements;

    public StatementArrayList() {
	statements = new ArrayList();
    }
    
    public StatementArrayList(StatementList l) {
	statements = new ArrayList(l.getStatements());
    }
    
    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.StatementList#add(org.nrg.dcm.edit.Statement)
     */
    public StatementList add(final Statement s) {
	if (null != s) {
	    statements.add(s);
	}
	return this;
    }
    
    public StatementList add(final StatementList s) {
	statements.addAll(s.getStatements());
	return this;
    }
    
    public List getStatements() {
	return Collections.unmodifiableList(statements);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.StatementList#getOperations(java.io.File, org.dcm4che2.data.DicomObject)
     */
    public List getOperations(final File f, DicomObject o) throws IOException {
	final List ops = new ArrayList();
	for (final Iterator sli = statements.iterator(); sli.hasNext(); ) {
	    final Statement s = (Statement)sli.next();
	    final Operation op = s.getOperation();
	    if (null != op && s.isConstrained()) {
		if (null == o) {
		    final DicomInputStream in = new DicomInputStream(f);
		    try {
			o = in.readDicomObject();
		    } finally {
			in.close();
		    }
		}
		if (s.matchesConstraint(f, o)) {
		    ops.add(op);
		}
	    } else {
		ops.add(op);
	    }
	}
	return ops;
    }


    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.StatementList#getOperations(java.io.File)
     */
    public List getOperations(final File f) throws IOException {
	return getOperations(f, null);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.StatementList#getActions(java.io.File, org.dcm4che2.data.DicomObject)
     */
    public List getActions(final File f, final DicomObject o)
    throws AttributeException {
	final List actions = new ArrayList();
	for (final Iterator sli = statements.iterator(); sli.hasNext(); ) {
	    final Statement s = (Statement)sli.next();
	    if (s.matchesConstraint(f, o)) {
		final Operation operation = s.getOperation();
		if (null != operation) {
		    final Action action = operation.makeAction(o);
		    if (null != action) {
			actions.add(action);
		    }
		}
	    }
	}
	return actions;
    }

    private final String LINE_SEPARATOR = System.getProperty("line.separator");

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
	final StringBuffer sb = new StringBuffer(super.toString());
	sb.append(":").append(LINE_SEPARATOR);
	for (final Iterator i = statements.iterator(); i.hasNext(); ) {
	    sb.append(i.next()).append(LINE_SEPARATOR);
	}
	return sb.toString();
    }
}
