/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomInputStream;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class StatementArrayList implements StatementList {
    private final List statements = new ArrayList();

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
    
    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.StatementList#getOperations(java.io.File, org.dcm4che2.data.DicomObject)
     */
    public List getOperations(final File f, final DicomObject o) throws IOException {
	final List ops = new ArrayList();
	for (final Iterator sli = statements.iterator(); sli.hasNext(); ) {
	    final Statement s = (Statement)sli.next();
	    if (s.isConstrained()) {
		final DicomObject dcmo;
		if (null == o) {
		    final DicomInputStream in = new DicomInputStream(f);
		    try {
			dcmo = in.readDicomObject();
		    } finally {
			in.close();
		    }
		} else {
		    dcmo = o;
		}
		if (s.matchesConstraint(f, dcmo)) {
		    ops.add(s.getOperation());
		}
	    } else {
		ops.add(s.getOperation());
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
    
    
    public List getActions(final File f, final DicomObject o)
    throws AttributeException {
	final List actions = new ArrayList();
	for (final Iterator sli = statements.iterator(); sli.hasNext(); ) {
	    final Statement s = (Statement)sli.next();
	    if (s.matchesConstraint(f, o)) {
		actions.add(s.getOperation().makeAction(o));
	    }
	}
	return actions;
    }
}
