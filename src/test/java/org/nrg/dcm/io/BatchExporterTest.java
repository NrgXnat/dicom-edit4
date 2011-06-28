/**
 * Copyright (c) 2011 Washington University
 */
package org.nrg.dcm.io;

import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

import org.easymock.MockControl;
import org.nrg.dcm.edit.Action;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.StatementList;
import org.nrg.io.FileWalkIterator;
import org.nrg.util.EditProgressMonitor;

import junit.framework.TestCase;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class BatchExporterTest extends TestCase {
    private static final File sampleDataDir = new File(System.getProperty("sample.data.dir"));
    private static final int nExports = sampleDataDir.list().length;
    
    private MockControl exporterControl,
    statementsControl,
    exportsIteratorControl,
    exportsCollectionControl,
    progressMonitorControl,
    actionControl;
    private Iterator sampleDataIterator;

    protected void setUp() {
        exporterControl = MockControl.createControl(DicomObjectExporter.class);
        statementsControl = MockControl.createControl(StatementList.class);
        exportsIteratorControl = MockControl.createControl(Iterator.class);
        exportsCollectionControl = MockControl.createControl(Collection.class);
        progressMonitorControl = MockControl.createControl(EditProgressMonitor.class);
        actionControl = MockControl.createControl(Action.class);
        
        sampleDataIterator = new FileWalkIterator(sampleDataDir, null);
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#BatchExporter(org.nrg.dcm.io.DicomObjectExporter, org.nrg.dcm.edit.StatementList, java.util.Iterator)}.
     */
    public void testBatchExporterDicomObjectExporterStatementListIterator() {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        final Iterator exports = (Iterator) exportsIteratorControl.getMock();
        final BatchExporter be = new BatchExporter(exporter, statements, exports);
        assertNotNull(be);
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#BatchExporter(org.nrg.dcm.io.DicomObjectExporter, org.nrg.dcm.edit.StatementList, java.util.Collection)}.
     */
    public void testBatchExporterDicomObjectExporterStatementListCollection() {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        final Collection exports = (Collection) exportsCollectionControl.getMock();
        final BatchExporter be = new BatchExporter(exporter, statements, exports);
        assertNotNull(be);
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#setProgressMonitor(org.nrg.util.EditProgressMonitor, int)}.
     */
    public void testSetProgressMonitor() {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        final Iterator exports = (Iterator) exportsIteratorControl.getMock();
        final BatchExporter be = new BatchExporter(exporter, statements, exports);
        final EditProgressMonitor pm = (EditProgressMonitor) progressMonitorControl.getMock();
        be.setProgressMonitor(pm, 0);
        assertTrue(0 == be.getProgress());
        be.setProgressMonitor(pm, 42);
        assertTrue(42 == be.getProgress());
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#isPending()}.
     */
    public void testIsPending() {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        final Iterator exports = (Iterator) exportsIteratorControl.getMock();
        final BatchExporter be = new BatchExporter(exporter, statements, exports);
        assertTrue(be.isPending());
        be.run();
        assertFalse(be.isPending());
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#getFailures()}.
     */
    public void testGetFailures() {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        final Iterator exports = (Iterator) exportsIteratorControl.getMock();
        final BatchExporter be = new BatchExporter(exporter, statements, exports);
        try {
            be.getFailures();
            fail("missed expected IllegalStateException");
        } catch (IllegalStateException ok) {}
        be.run();
        assertTrue(be.getFailures().isEmpty());
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#getProgress()}.
     */
    public void testGetProgress() {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        final Iterator exports = (Iterator) exportsIteratorControl.getMock();
        final BatchExporter be = new BatchExporter(exporter, statements, exports);
        final EditProgressMonitor pm = (EditProgressMonitor) progressMonitorControl.getMock();
        be.setProgressMonitor(pm, 0);
        assertTrue(0 == be.getProgress());
        be.setProgressMonitor(pm, 42);
        assertTrue(42 == be.getProgress());
    }

    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#run()}.
     */
    public void testRun() throws Exception {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        final StatementList statements = (StatementList) statementsControl.getMock();
        statements.getActions(null, null);
        statementsControl.setMatcher(MockControl.ALWAYS_MATCHER);
        statementsControl.setReturnValue(Collections.emptyList(), nExports);
        statementsControl.replay();
        
        final BatchExporter be = new BatchExporter(exporter, statements, sampleDataIterator);
        be.run();
        assertTrue(be.getFailures().isEmpty());
    }
    
    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#run()}.
     */
    public void testRunWithExportErrors() throws Exception {
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        exporter.export(null, null);
        exporterControl.setMatcher(MockControl.ALWAYS_MATCHER);
        exporterControl.setThrowable(new OutOfMemoryError(), nExports);
        exporter.close();
        exporterControl.setVoidCallable();
        exporterControl.replay();
        
        final StatementList statements = (StatementList) statementsControl.getMock();
        statements.getActions(null, null);
        statementsControl.setMatcher(MockControl.ALWAYS_MATCHER);
        statementsControl.setReturnValue(Collections.emptyList(), nExports);
        statementsControl.replay();

        final BatchExporter be = new BatchExporter(exporter, statements, sampleDataIterator);
        be.run();
        assertTrue(nExports == be.getFailures().size());
    }
    
    /**
     * Test method for {@link org.nrg.dcm.io.BatchExporter#run()}.
     */
    public void testRunWithScriptErrors() throws Exception {
        final int nWorking = 5;
        
        final DicomObjectExporter exporter = (DicomObjectExporter) exporterControl.getMock();
        exporter.export(null, null);
        exporterControl.setMatcher(MockControl.ALWAYS_MATCHER);
        exporterControl.setVoidCallable(nExports);
        exporter.close();
        exporterControl.setVoidCallable();
        exporterControl.replay();
        
        final Action action = (Action) actionControl.getMock();
        action.apply();
        actionControl.setVoidCallable(nWorking);
        actionControl.replay();

        final StatementList statements = (StatementList) statementsControl.getMock();
        statements.getActions(null, null);
        statementsControl.setMatcher(MockControl.ALWAYS_MATCHER);
        statementsControl.setReturnValue(Collections.singletonList(action), nWorking);
        statementsControl.setDefaultThrowable(new ScriptEvaluationException("mock"));
        statementsControl.replay();
        
        final BatchExporter be = new BatchExporter(exporter, statements, sampleDataIterator);
        be.run();
        assertTrue(nExports == be.getFailures().size() + nWorking);
    }
}
