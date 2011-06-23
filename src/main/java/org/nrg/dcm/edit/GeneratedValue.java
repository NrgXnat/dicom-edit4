/**
 * Copyright (c) 2009,2011 Washington University
 */
package org.nrg.dcm.edit;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public class GeneratedValue implements Value {
    private final GeneratorScope scope;
    private final int tag;
    private final String label;
    private final List params;

    public GeneratedValue(final GeneratorScope scope, final int tag, final String label, final List params) {
        this.scope = scope;
        this.tag = tag;
        this.label = label;
        this.params = Collections.unmodifiableList(new ArrayList(params));
    }


    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getTags()
     */
    public Set getTags() {
        final Set tags = new TreeSet();
        tags.add(new Integer(tag));
        for (final Iterator i = params.iterator(); i.hasNext(); ) {
            tags.addAll(((Value)i.next()).getTags());
        }
        return tags;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#getVariables()
     */
    public Set getVariables() {
        final Set vars = new HashSet();
        for (final Iterator i = params.iterator(); i.hasNext(); ) {
            vars.addAll(((Value)i.next()).getVariables());
        }
        return vars;
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
     */
    public String on(final DicomObject o) throws ScriptEvaluationException {
        final List values = new ArrayList(params.size());
        for (final Iterator i = params.iterator(); i.hasNext(); ) {
            values.add(((Value)i.next()).on(o));
        }
        return scope.getValue(label, tag, o.getString(tag), values);
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.Value#on(java.util.Map)
     */
    public String on(final Map m) throws ScriptEvaluationException {
        final List values = new ArrayList(params.size());
        for (final Iterator i = params.iterator(); i.hasNext(); ) {
            values.add(((Value)i.next()).on(m));
        }
        final Object v = m.get(new Integer(tag));
        final String sv;
        if (null == v) {
            sv = null;
        } else if (v instanceof Collection) {
            sv = DicomUtils.join(((Collection) v).toArray(), ",");
        } else {
            sv = v.toString();
        }
        return scope.getValue(label, tag, sv, values);
    }
}
