/*
 * DicomBrowser: org.nrg.dcm.edit.Constraint
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.util.Collections;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.dcm4che2.data.DicomObject;

/**
 * Represents a constraint on an Operation.
 *
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class Constraint {
    private final ConstraintMatch _match;
    private final Set<File>       _files;

    public Constraint(final ConstraintMatch match) {
        this(match, Collections.emptyList());
    }

    public Constraint(final ConstraintMatch match, final File file) {
        this(match, Collections.singletonList(file));
    }

    public Constraint(final ConstraintMatch match, final Iterable<File> files) {
        _match = match;
        _files = StreamSupport.stream(files.spliterator(), false).collect(Collectors.toSet());
        if (null == _match && _files.isEmpty()) {
            throw new IllegalArgumentException("Either value constraint or file list must be provided");
        }
    }

    boolean matches(final File file, final DicomObject dicomObject) throws ScriptEvaluationException {
        assert _match != null || !_files.isEmpty();
        if (_match != null && !_match.matches(dicomObject)) {
            return false;
        }
        return _files.isEmpty() || _files.contains(file);
    }

    public SortedSet<Integer> getTags() {
        return _match.getTags();
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return _match.toString();
    }
}
