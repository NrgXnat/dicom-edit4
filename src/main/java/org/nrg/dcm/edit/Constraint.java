/**
 * Copyright (c) 2006-2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.HashSet;

import org.dcm4che2.data.DicomObject;

/**
 * Represents a constraint on an Operation.
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 */
public class Constraint {
    private static final Collection emptyCollection = Collections.unmodifiableCollection(new ArrayList(0));
    private final ConstraintMatch m;
    private final Set files;

    public Constraint(final ConstraintMatch m) {
	this(m, emptyCollection);
    }
    
    public Constraint(final ConstraintMatch m, final File f) {
	this(m, Collections.singletonList(f));
    }

    public Constraint(final ConstraintMatch m, final Collection fs) {
	this.m = m;
	files = new HashSet(fs);
	if (null == m && files.isEmpty()) {
	    throw new IllegalArgumentException("Either value constraint or file list must be provided");
	}
    }

    boolean matches(final File f, final DicomObject o) {
	assert m != null || !files.isEmpty();
	if (m != null && !m.matches(o)) {
	    return false;
	}
	return files.isEmpty() || files.contains(f);
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() { return m.toString(); }
}
