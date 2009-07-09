/**
 * Copyright (c) 2009 Washington University
 */
package org.nrg.dcm.io;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.data.UID;
import org.dcm4che2.io.DicomInputStream;
import org.dcm4che2.io.StopTagInputHandler;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class IOUtils {
    private IOUtils() {}	// prevent instantiation

    /**
     * Returns the Transfer Syntax UID for the given DicomObject
     * @param o DicomObject
     * @return Transfer Syntax UID
     */
    public static final String getTransferSyntaxUID(final DicomObject o) {
      final String ts = o.getString(Tag.TransferSyntaxUID);
      // Default TS UID is Implicit VR LE (PS 3.5, Section 10)
      return null == ts ? UID.ImplicitVRLittleEndian : ts;
    }
    
    private static final String GZIP_SUFFIX = ".gz";
    
    public static DicomObject read(final File file, final int maxTag)
    throws IOException {
      InputStream fin = new FileInputStream(file);
      try {
        if (file.getName().endsWith(GZIP_SUFFIX)) {
          fin = new GZIPInputStream(fin);
        }
        final BufferedInputStream bin = new BufferedInputStream(fin);
        try {
          final DicomInputStream in = new DicomInputStream(bin);
          try {
            if (maxTag > 0) {
              // Always load the SOP Class UID, at least.
              in.setHandler(new StopTagInputHandler(1 + Math.max(maxTag, Tag.SOPClassUID)));
            }
            final DicomObject o = in.readDicomObject();
            if (o.contains(Tag.FileMetaInformationVersion)) {
              // looks part 10 compliant; assume it's valid
              return o;
            } else if (o.contains(Tag.SOPClassUID)) {
              // non-part-10 compliant file has SOP Class UID set; it's
              // probably okay.
              return o;
            } else {
              throw new IOException(file.getPath()
                  + " is not a valid DICOM object: no SOP class UID");
            }
          } catch (IOException e) {
            throw e;
          } catch (Exception e) {
            throw new IOException(file.getPath() + " could not be read: "
                + e.getMessage());
          } finally {
            try { in.close(); } catch (IOException ignore) {}
          }
        } finally {
          try { bin.close(); } catch (IOException ignore) {}
        }
      } finally {
        try { fin.close(); } catch (IOException ignore) {}
      }
    }

}
