/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.dcm4che2.data.DicomObject;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface StatementList {
    StatementList add(Statement s);
    
    StatementList add(StatementList l);
    
    List getStatements();
    
    /**
     * For all contained Statements, get all Operations that
     * apply to the File f, with corresponding DicomObject o.
     * In many cases (mostly, if we have no constraints) we can get by
     * without o, so o=null is valid.  If o is null, the object is loaded
     * from file if it's needed.
     * @param f the File containing the object
     * @param o the corresponding DicomObject (can be null)
     * @return List of Operations applicable to the named File
     * @throws IOException
     */
    List getOperations(File f, DicomObject o) throws IOException,ScriptEvaluationException;
    
    List getOperations(File f) throws IOException,ScriptEvaluationException;
    
    List getActions(File f, DicomObject o) throws AttributeException,ScriptEvaluationException;
}
