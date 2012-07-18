/**
 * Copyright (c) 2012 Washington University
 */
package org.nrg.dcm.edit.fn;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.dcm4che2.data.DicomObject;
import org.nrg.dcm.edit.IntegerValue;
import org.nrg.dcm.edit.ScriptEvaluationException;
import org.nrg.dcm.edit.ScriptFunction;
import org.nrg.dcm.edit.Value;
import org.nrg.dcm.edit.Variable;
import org.nrg.io.MapCachedFileProduct;
import org.nrg.io.MapCachedFileProduct.CacheEntry;
import org.nrg.io.XSSFWorkbookFileProduct;
import org.nrg.util.CheckedExceptionFunction;
import org.nrg.util.NamedFileFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.collect.Sets;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class SpreadsheetLookup implements ScriptFunction {
    public static final String name = "spreadsheet";

    private final Logger logger = LoggerFactory.getLogger(SpreadsheetLookup.class);
    private final CheckedExceptionFunction<String,Workbook,? extends Exception> workbookProvider;
    
    public SpreadsheetLookup(CheckedExceptionFunction<String,Workbook,? extends Exception> workbookProvider) {
        this.workbookProvider = workbookProvider;
    }
        
    public SpreadsheetLookup() {
        this(new NamedFileFunction<Workbook,IOException>(
                new MapCachedFileProduct<Workbook,IOException>(
                        new HashMap<File,CacheEntry<Workbook>>(),
                        new XSSFWorkbookFileProduct())));
    }
    
    private String getCellAsString(final Cell cell) {
        switch (cell.getCellType()) {
        case Cell.CELL_TYPE_STRING:
            return cell.getStringCellValue(); 

        case Cell.CELL_TYPE_NUMERIC:
            if (DateUtil.isCellDateFormatted(cell)) {
                return cell.getDateCellValue().toString();
            } else {
                return String.valueOf(cell.getNumericCellValue());
            }

        default:
            return null;
        }    
    }

    private String apply(final Sheet sheet, final String key,
            final int keycol, final int valcol)
    throws IOException {
        for (final Row row : sheet) {
            final String keyval = getCellAsString(row.getCell(keycol));
            logger.trace("checking key {} against {}", keyval, key);
            if (key.equals(keyval)) {
                final String v = getCellAsString(row.getCell(valcol));
                logger.trace("matched; {} -> {}", key, v);
                return v;
            }
        }
        return null;
    }

    private int getColumnIndex(final Value value, final Sheet sheet) {
        if (value instanceof IntegerValue) {
            return ((IntegerValue)value).getValue();
        } else {
            // TODO: look up column by name?
            throw new UnsupportedOperationException();
        }
    }

    /* (non-Javadoc)
     * @see org.nrg.dcm.edit.ScriptFunction#apply(java.util.List)
     */
    public Value apply(final List<? extends Value> args) throws ScriptEvaluationException {
        if (args.size() < 2) {
            throw new ScriptEvaluationException("usage: " + name +
                    "[filename, key, {, key-index {, val-index}}]");
        }
        final Value vFilename = args.get(0);
        final Value vKey = args.get(1);
        final Value vKeyCol = args.size() > 2 ? args.get(2) : new IntegerValue(0);
        final Value vValCol = args.size() > 3 ? args.get(3) : new IntegerValue(1);

        return new Value() {
            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(java.util.Map)
             */
            public String on(Map<Integer,String> m) throws ScriptEvaluationException {
                final Workbook workbook;
                try {
                    workbook = workbookProvider.apply(vFilename.on(m));
                } catch (Throwable t) {
                    throw new ScriptEvaluationException(t);
                }
                final Sheet sheet = workbook.getSheetAt(workbook.getActiveSheetIndex());
                try {
                    return apply(sheet, vKey.on(m),
                            getColumnIndex(vKeyCol, sheet),
                            getColumnIndex(vValCol, sheet));
                } catch (IOException e) {
                    throw new ScriptEvaluationException(e);
                }
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#on(org.dcm4che2.data.DicomObject)
             */
            public String on(DicomObject o) throws ScriptEvaluationException {
                final Workbook workbook;
                try {
                    workbook = workbookProvider.apply(vFilename.on(o));
                } catch (Throwable t) {
                    throw new ScriptEvaluationException(t);
                }
                final Sheet sheet = workbook.getSheetAt(workbook.getActiveSheetIndex());
                try {
                    return apply(sheet, vKey.on(o),
                            getColumnIndex(vKeyCol, sheet),
                            getColumnIndex(vValCol, sheet));

                } catch (IOException e) {
                    throw new ScriptEvaluationException(e);
                }
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getVariables()
             */
            public Set<Variable> getVariables() {
                final Set<Variable> vars = Sets.newLinkedHashSet();
                vars.addAll(vFilename.getVariables());
                vars.addAll(vKey.getVariables());
                return vars;
            }

            /*
             * (non-Javadoc)
             * @see org.nrg.dcm.edit.Value#getTags()
             */
            public SortedSet<Integer> getTags() {
                final SortedSet<Integer> tags = Sets.newTreeSet();
                tags.addAll(vFilename.getTags());
                tags.addAll(vKey.getTags());
                return tags;
            }
        };
    }
}
