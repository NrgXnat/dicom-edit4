/**
 * Copyright (c) 2012 Washington University
 */
package org.nrg.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.nrg.util.CheckedExceptionFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class XSSFWorkbookFileProduct implements CheckedExceptionFunction<File,Workbook,IOException> {
    private final Logger logger = LoggerFactory.getLogger(XSSFWorkbookFileProduct.class);

    public Workbook apply(final File name) throws IOException {
        IOException ioexception = null;
        final InputStream in = new FileInputStream(name);
        try {
            return new XSSFWorkbook(in);
        } finally {
            try {
                in.close();
            } catch (IOException e) {
                if (null == ioexception) {
                    throw e;
                } else {
                    logger.error("unable to close " + name, e);
                    throw ioexception;
                }
            }
        }  
    }
}
