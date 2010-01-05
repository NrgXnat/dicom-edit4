import java.io.*;
import org.antlr.runtime.*;
import org.antlr.runtime.debug.DebugEventSocketProxy;

import org.nrg.dcm.edit.*;


public class __Test__ {

    public static void main(String args[]) throws Exception {
        EditDCMLexer lex = new EditDCMLexer(new ANTLRFileStream("/Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/output/__Test___input.txt", "UTF8"));
        CommonTokenStream tokens = new CommonTokenStream(lex);

        EditDCMParser g = new EditDCMParser(tokens, 49100, null);
        try {
            g.script();
        } catch (RecognitionException e) {
            e.printStackTrace();
        }
    }
}