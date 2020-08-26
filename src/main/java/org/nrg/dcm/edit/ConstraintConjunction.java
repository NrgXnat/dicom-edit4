/*
 * DicomBrowser: org.nrg.dcm.edit.ConstraintConjunction
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.apache.commons.lang3.StringUtils;
import org.dcm4che2.data.DicomObject;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class ConstraintConjunction implements ConstraintMatch {
    private final List<ConstraintMatch> _predicates;
    private final SortedSet<Integer>    _tags;

    public ConstraintConjunction(final ConstraintMatch predicate) {
        this(Collections.singletonList(predicate));
    }

    public ConstraintConjunction(final Iterable<ConstraintMatch> predicates) {
        _predicates = StreamSupport.stream(predicates.spliterator(), false).collect(Collectors.toList());
        _tags = _predicates.stream().map(ConstraintMatch::getTags).flatMap(Collection::stream).collect(Collectors.toCollection(TreeSet::new));
    }

    public SortedSet<Integer> getTags() {
        return _tags;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ConstraintMatch#matches(org.dcm4che2.data.DicomObject)
     */
    public boolean matches(final DicomObject dicomObject) throws ScriptEvaluationException {
        try {
            return _predicates.parallelStream().allMatch(predicate -> matches(dicomObject, predicate));
        } catch (RuntimeException e) {
            if (e.getCause() instanceof ScriptEvaluationException) {
                throw (ScriptEvaluationException) e.getCause();
            }
            throw e;
        }
    }

    public String toString() {
        return "ConstraintConjunction: " + (_predicates.isEmpty() ? "[TRUE]" : StringUtils.join(_predicates, " AND "));
    }

    private boolean matches(final DicomObject dicomObject, final ConstraintMatch predicate) {
        try {
            return predicate.matches(dicomObject);
        } catch (ScriptEvaluationException e) {
            throw new RuntimeException(e);
        }
    }
}
