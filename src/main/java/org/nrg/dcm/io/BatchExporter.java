/*
 * DicomBrowser: org.nrg.dcm.io.BatchExporter
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.io;

import java.io.File;
import java.net.URI;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import lombok.extern.slf4j.Slf4j;
import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.DicomUtils;
import org.nrg.dcm.edit.Action;
import org.nrg.dcm.edit.Operation;
import org.nrg.dcm.edit.Statement;
import org.nrg.util.CanceledOperationException;
import org.nrg.util.EditProgressMonitor;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
@Slf4j
public final class BatchExporter implements Runnable {
    private static final Exception              canceledException = new CanceledOperationException();
    private final        DicomObjectExporter    objectExporter;
    private final        List<Statement>        statements;
    private final        Iterator<?>            toExport;
    private              EditProgressMonitor    pm                = null;
    private              int                    progress          = -1;
    private final        Map<Object, Throwable> failures          = new LinkedHashMap<>();
    private              boolean                isPending         = true;

    public BatchExporter(final DicomObjectExporter objectExporter, final Iterable<Statement> statements, final Iterator<?> toExport) {
        this.objectExporter = objectExporter;
        this.statements = StreamSupport.stream(statements.spliterator(), false).collect(Collectors.toList());
        this.toExport = toExport;
    }

    public BatchExporter(final DicomObjectExporter objectExporter,
                         final List<Statement> statements, final Iterable<?> toExport) {
        this(objectExporter, statements, toExport.iterator());
    }

    public void setProgressMonitor(final EditProgressMonitor pm, final int progress) {
        this.pm = pm;
        this.progress = progress;
    }

    /**
     * Checks the status of the export operation.
     *
     * @return true if the operation is running or waiting to start; false if finished
     */
    public boolean isPending() {
        return isPending;
    }

    /**
     * Returns a description of which exportables failed and why; if empty, all data
     * were exported successfully.
     *
     * @return Map Object -> Exception mapping exportables to the cause of export failure
     */
    public Map<?, Throwable> getFailures() {
        if (isPending) {
            throw new IllegalStateException("export not yet complete");
        } else {
            return failures;
        }
    }

    /**
     * Returns the progress monitor progress value.
     *
     * @return the most recent argument to setProgress()
     */
    public int getProgress() {
        return progress;
    }

    public void run() {
        final EditProgressMonitor pm = this.pm;

        while (toExport.hasNext()) {
            final Object t = toExport.next();
            if (null != pm) {
                if (pm.isCanceled()) {
                    failures.put(t, canceledException);
                    while (toExport.hasNext()) {
                        failures.put(toExport.next(), canceledException);
                    }
                    isPending = true;
                    return;
                } else {
                    pm.setNote(t.toString());
                }
            }
            log.trace("Checking {}", t);

            final File        f;
            final DicomObject o;
            try {
                if (t instanceof File) {
                    f = (File) t;
                    o = DicomUtils.read(f);
                } else if (t instanceof URI) {
                    final URI uri = (URI) t;
                    if ("file".equals(uri.getScheme())) {
                        f = new File(uri);
                        o = DicomUtils.read(f);
                    } else {
                        f = null;
                        o = DicomUtils.read(uri);
                    }
                } else if (t instanceof DicomObject) {
                    f = null;
                    o = (DicomObject) t;
                } else {
                    failures.put(t,
                                 new IllegalArgumentException("cannot export class "
                                                              + t.getClass().getName()));
                    continue;
                }
            } catch (Throwable e) {
                log.debug("load failed for {}", t, e);
                failures.put(t, e);
                continue;
            }

            try {
                List<Action> actions           = new ArrayList<>();
                List<Action> additions         = new ArrayList<>();
                List<Object> removedOperations = new ArrayList<>();

                for (final Action a : Statement.getActions(statements, f, o)) {
                    if (a.toString().contains(Operation.ADD)) {
                        additions.add(a);
                    } else {
                        actions.add(a);
                    }
                }
                for (final Action a : additions) {
                    a.apply();
                }
                for (final Action a : actions) {
                    if (removedOperations.contains(a)) {
                        continue;
                    }
                    a.apply();
                    if (a.toString().contains(Operation.DELETE)) {
                        int difference = a.getDifference();
                        for (final Action action : actions) {
                            if (a.getRow() < action.getRow() && a != action) {
                                if (a.getRow() + difference > action.getRow()) {
                                    removedOperations.add(action);
                                } else {
                                    action.setRow(action.getRow() - difference);
                                }
                            }
                        }
                    }
                }

            } catch (Throwable e) {
                log.debug("script application failed for {}", t, e);
                failures.put(t, e);
            }

            try {
                log.trace("exporting {}", t);
                objectExporter.export(o, f);
                progress++;
                if (null != pm) {
                    pm.setProgress(progress);
                }
            } catch (Throwable e) {
                log.debug("export failed for {}", t, e);
                failures.put(t, e);
            }
        }

        objectExporter.close();
        if (null != pm) {
            pm.close();
        }

        log.debug("Export completed");
        if (!failures.isEmpty()) {
            log.debug("Failures: {}", failures);
        }
        isPending = false;
    }
}
