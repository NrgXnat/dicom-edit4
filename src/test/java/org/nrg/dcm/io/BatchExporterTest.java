/*
 * DicomBrowser: org.nrg.dcm.io.BatchExporterTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.io;

import org.easymock.EasyMock;
import org.easymock.EasyMockRunner;
import org.easymock.IMocksControl;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.nrg.dcm.edit.Operation;
import org.nrg.dcm.edit.Statement;
import org.nrg.io.FileWalkIterator;
import org.nrg.util.EditProgressMonitor;

import java.io.File;
import java.util.*;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
@RunWith(EasyMockRunner.class)
@SuppressWarnings({"ResultOfMethodCallIgnored"})
public class BatchExporterTest {
    private static final File DATA_FOLDER = new File("src/test/resources/dicom");
    private static final int  nExports    = Objects.requireNonNull(DATA_FOLDER.list()).length;

    //    private IMocksControl exporterControl,
//            exportsIteratorControl,
//            progressMonitorControl,
//            actionControl,
//            operationControl;
    private Iterator<File> sampleDataIterator;

    @Before
    public void setUp() {
//        exporterControl = EasyMock.createMock(DicomObjectExporter.class);
//        final DicomObjectExporter exporter = EasyMock.createMock(DicomObjectExporter.class);
//        exportsIteratorControl = EasyMock.createMock(Iterator.class);
//        progressMonitorControl = EasyMock.createMock(EditProgressMonitor.class);
//        actionControl = EasyMock.createMock(Action.class);
//        operationControl = EasyMock.createMock(Operation.class);
        sampleDataIterator = new FileWalkIterator(DATA_FOLDER, null);
    }

    /**
     * Test method for {@link BatchExporter#BatchExporter(DicomObjectExporter, Iterable, Iterator)}.
     */
    @Test
    public void testBatchExporterDicomObjectExporterStatementListIterator() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final Iterator<File>      exports             = EasyMock.createMock(Iterator.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, new ArrayList<>(), exports);
        Assert.assertNotNull(batchExporter);
    }

    /**
     * Test method for {@link BatchExporter#BatchExporter(DicomObjectExporter, Iterable, Iterator)}.
     */
    @Test
    public void testBatchExporterDicomObjectExporterStatementListCollection() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final Iterator<File>      exports             = EasyMock.createMock(Iterator.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, new ArrayList<>(), exports);
        Assert.assertNotNull(batchExporter);
    }

    /**
     * Test method for {@link BatchExporter#setProgressMonitor(EditProgressMonitor, int)}.
     */
    @Test
    public void testSetProgressMonitor() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final Iterator<File>      exports             = EasyMock.createMock(Iterator.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, new ArrayList<>(), exports);
        final EditProgressMonitor progressMonitor     = EasyMock.createMock(EditProgressMonitor.class);
        batchExporter.setProgressMonitor(progressMonitor, 0);
        Assert.assertEquals(0, batchExporter.getProgress());
        batchExporter.setProgressMonitor(progressMonitor, 42);
        Assert.assertEquals(42, batchExporter.getProgress());
    }

    /**
     * Test method for {@link BatchExporter#isPending()}.
     */
    @Test
    public void testIsPending() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final Iterator<File>      exports             = EasyMock.createMock(Iterator.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, new ArrayList<>(), exports);
        Assert.assertTrue(batchExporter.isPending());
        batchExporter.run();
        Assert.assertFalse(batchExporter.isPending());
    }

    /**
     * Test method for {@link BatchExporter#getFailures()}.
     */
    @Test
    public void testGetFailures() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final Iterator<File>      exports             = EasyMock.createMock(Iterator.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, new ArrayList<>(), exports);
        try {
            batchExporter.getFailures();
            Assert.fail("missed expected IllegalStateException");
        } catch (IllegalStateException ok) {
        }
        batchExporter.run();
        Assert.assertTrue(batchExporter.getFailures().isEmpty());
    }

    /**
     * Test method for {@link BatchExporter#getProgress()}.
     */
    @Test
    public void testGetProgress() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final Iterator<File>      exports             = EasyMock.createMock(Iterator.class);
        final EditProgressMonitor progressMonitor     = EasyMock.createMock(EditProgressMonitor.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, new ArrayList<>(), exports);
        batchExporter.setProgressMonitor(progressMonitor, 0);
        Assert.assertEquals(0, batchExporter.getProgress());
        batchExporter.setProgressMonitor(progressMonitor, 42);
        Assert.assertEquals(42, batchExporter.getProgress());
    }

    /**
     * Test method for {@link BatchExporter#run()}.
     */
    @Test
    public void testRun() {
        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        final BatchExporter       batchExporter       = new BatchExporter(dicomObjectExporter, Collections.emptyList(), sampleDataIterator);
        batchExporter.run();
        Assert.assertTrue(batchExporter.getFailures().isEmpty());
    }

    /**
     * Test method for {@link BatchExporter#run()}.
     */
    @Test
    @Ignore("Need to migrate EasyMock configuration")
    public void testRunWithExportErrors() throws Exception {
        final IMocksControl       control             = EasyMock.createControl();
        final DicomObjectExporter dicomObjectExporter = control.mock(DicomObjectExporter.class);
        dicomObjectExporter.export(null, null);
        /*
        dicomObjectExporter.setMatcher(MockControl.ALWAYS_MATCHER);
        exporterControl.setThrowable(new OutOfMemoryError(), nExports);
        exporter.close();
        exporterControl.setVoidCallable();
        exporterControl.replay();
        */

        final List<Statement> statements = new ArrayList<>();
//        final StatementList statements = (StatementList) statementsControl.getMock();
//        statements.getActions(null, null);
//        statementsControl.setMatcher(MockControl.ALWAYS_MATCHER);
//        statementsControl.setReturnValue(Collections.emptyList(), nExports);
//        statementsControl.replay();

        final BatchExporter batchExporter = new BatchExporter(dicomObjectExporter, statements, sampleDataIterator);
        batchExporter.run();
        Assert.assertEquals(nExports, batchExporter.getFailures().size());
    }

    /**
     * Test method for {@link BatchExporter#run()}.
     */
    @Test
    @Ignore("Need to migrate EasyMock configuration or use another mock library.")
    public void testRunWithScriptErrors() {
        final int nWorking = 3;

        final DicomObjectExporter dicomObjectExporter = EasyMock.createMock(DicomObjectExporter.class);
        /*
        exporter.export(null, null);
        exporterControl.setMatcher(MockControl.ALWAYS_MATCHER);
        exporterControl.setVoidCallable(nExports);
        exporter.close();
        exporterControl.setVoidCallable();
        exporterControl.replay();
        */

        // final Action action = EasyMock.createMock(Action.class);
        /*
        action.apply();
        actionControl.setVoidCallable(nWorking);
        actionControl.replay();
        */

        final Operation operation = EasyMock.createMock(Operation.class);
        // expect(operation.makeAction(action)).andReturn(action);
        /*
        operation.makeAction(null);
        operationControl.setMatcher(MockControl.ALWAYS_MATCHER);
        operationControl.setReturnValue(action, nWorking);
        operationControl.setDefaultThrowable(new AttributeMissingException(0));
        operationControl.replay();
        */

        final BatchExporter batchExporter = new BatchExporter(dicomObjectExporter, Collections.singletonList(new Statement(null, operation)), sampleDataIterator);
        batchExporter.run();
        Assert.assertEquals(nExports - nWorking, batchExporter.getFailures().size());
    }
}
