/**
 * Copyright (c) 2008-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class ConstraintConjunction implements ConstraintMatch {
    private final Collection predicates;

    public ConstraintConjunction(final ConstraintMatch predicate) {
	this(Collections.singletonList(predicate));
    }

    public ConstraintConjunction(final Collection predicates) {
	this.predicates = new ArrayList(predicates);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ConstraintMatch#matches(org.dcm4che2.data.DicomObject)
     */
    public boolean matches(final DicomObject o) {
	for (final Iterator pi = predicates.iterator(); pi.hasNext(); ) {
	    final ConstraintMatch predicate = (ConstraintMatch)pi.next();
	    if (!predicate.matches(o)) {
		return false;
	    }
	}
	return true;
    }

    public String toString() {
	final StringBuffer sb = new StringBuffer("ConstraintConjunction: ");
	final Iterator i = predicates.iterator();
	if (i.hasNext()) {
	    sb.append(i.next());
	} else {
	    sb.append("[TRUE]");
	}
	while (i.hasNext()) {
	    sb.append(" AND ");
	    sb.append(i.next());
	}
	return sb.toString();
    }

}
