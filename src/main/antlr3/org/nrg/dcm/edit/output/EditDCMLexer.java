// $ANTLR 3.2 Sep 23, 2009 12:02:23 /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g 2010-01-05 14:48:12

	package org.nrg.dcm.edit;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class EditDCMLexer extends Lexer {
    public static final int HEXWORD=25;
    public static final int UNICODE_ESC=29;
    public static final int OCTAL_ESC=30;
    public static final int NUMBER=23;
    public static final int NEW=13;
    public static final int RIGHT=5;
    public static final int EQUALS=9;
    public static final int DELETE=8;
    public static final int ID=16;
    public static final int EOF=-1;
    public static final int LPAREN=24;
    public static final int TAG=27;
    public static final int RPAREN=26;
    public static final int ECHO=12;
    public static final int ESC_SEQ=20;
    public static final int WS=18;
    public static final int NEWLINE=19;
    public static final int MATCHES=10;
    public static final int COMMA=6;
    public static final int LEFT=4;
    public static final int HIDDEN=15;
    public static final int ASSIGN=11;
    public static final int DESCRIBE=14;
    public static final int DIGIT=22;
    public static final int COMMENT=17;
    public static final int CONSTRAINS=7;
    public static final int STRING=21;
    public static final int HEXDIGIT=28;

    // delegates
    // delegators

    public EditDCMLexer() {;} 
    public EditDCMLexer(CharStream input) {
        this(input, new RecognizerSharedState());
    }
    public EditDCMLexer(CharStream input, RecognizerSharedState state) {
        super(input,state);

    }
    public String getGrammarFileName() { return "/Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g"; }

    // $ANTLR start "LEFT"
    public final void mLEFT() throws RecognitionException {
        try {
            int _type = LEFT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:7:6: ( '[' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:7:8: '['
            {
            match('['); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "LEFT"

    // $ANTLR start "RIGHT"
    public final void mRIGHT() throws RecognitionException {
        try {
            int _type = RIGHT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:8:7: ( ']' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:8:9: ']'
            {
            match(']'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RIGHT"

    // $ANTLR start "COMMA"
    public final void mCOMMA() throws RecognitionException {
        try {
            int _type = COMMA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:9:7: ( ',' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:9:9: ','
            {
            match(','); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "COMMA"

    // $ANTLR start "CONSTRAINS"
    public final void mCONSTRAINS() throws RecognitionException {
        try {
            int _type = CONSTRAINS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:11:12: ( ':' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:11:14: ':'
            {
            match(':'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "CONSTRAINS"

    // $ANTLR start "DELETE"
    public final void mDELETE() throws RecognitionException {
        try {
            int _type = DELETE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:12:8: ( '-' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:12:10: '-'
            {
            match('-'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "DELETE"

    // $ANTLR start "EQUALS"
    public final void mEQUALS() throws RecognitionException {
        try {
            int _type = EQUALS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:13:8: ( '=' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:13:10: '='
            {
            match('='); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "EQUALS"

    // $ANTLR start "MATCHES"
    public final void mMATCHES() throws RecognitionException {
        try {
            int _type = MATCHES;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:14:9: ( '~' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:14:11: '~'
            {
            match('~'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "MATCHES"

    // $ANTLR start "ASSIGN"
    public final void mASSIGN() throws RecognitionException {
        try {
            int _type = ASSIGN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:15:8: ( ':=' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:15:10: ':='
            {
            match(":="); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "ASSIGN"

    // $ANTLR start "ECHO"
    public final void mECHO() throws RecognitionException {
        try {
            int _type = ECHO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:17:6: ( 'echo' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:17:8: 'echo'
            {
            match("echo"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "ECHO"

    // $ANTLR start "NEW"
    public final void mNEW() throws RecognitionException {
        try {
            int _type = NEW;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:18:5: ( 'new' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:18:7: 'new'
            {
            match("new"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "NEW"

    // $ANTLR start "DESCRIBE"
    public final void mDESCRIBE() throws RecognitionException {
        try {
            int _type = DESCRIBE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:19:9: ( 'describe' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:19:11: 'describe'
            {
            match("describe"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "DESCRIBE"

    // $ANTLR start "HIDDEN"
    public final void mHIDDEN() throws RecognitionException {
        try {
            int _type = HIDDEN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:20:8: ( 'hidden' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:20:10: 'hidden'
            {
            match("hidden"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "HIDDEN"

    // $ANTLR start "ID"
    public final void mID() throws RecognitionException {
        try {
            int _type = ID;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:28:5: ( ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )* )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:28:7: ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
            {
            if ( (input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
                input.consume();

            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;}

            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:28:31: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( ((LA1_0>='0' && LA1_0<='9')||(LA1_0>='A' && LA1_0<='Z')||LA1_0=='_'||(LA1_0>='a' && LA1_0<='z')) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:
            	    {
            	    if ( (input.LA(1)>='0' && input.LA(1)<='9')||(input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "ID"

    // $ANTLR start "COMMENT"
    public final void mCOMMENT() throws RecognitionException {
        try {
            int _type = COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:32:5: ( '//' (~ ( '\\n' | '\\r' ) )* ( '\\r' )? '\\n' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:32:9: '//' (~ ( '\\n' | '\\r' ) )* ( '\\r' )? '\\n'
            {
            match("//"); 

            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:32:14: (~ ( '\\n' | '\\r' ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0>='\u0000' && LA2_0<='\t')||(LA2_0>='\u000B' && LA2_0<='\f')||(LA2_0>='\u000E' && LA2_0<='\uFFFF')) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:32:14: ~ ( '\\n' | '\\r' )
            	    {
            	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='\t')||(input.LA(1)>='\u000B' && input.LA(1)<='\f')||(input.LA(1)>='\u000E' && input.LA(1)<='\uFFFF') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:32:28: ( '\\r' )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0=='\r') ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:32:28: '\\r'
                    {
                    match('\r'); 

                    }
                    break;

            }

            match('\n'); 
            _channel=HIDDEN;

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "COMMENT"

    // $ANTLR start "WS"
    public final void mWS() throws RecognitionException {
        try {
            int _type = WS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:35:5: ( ( ' ' | '\\t' | ( '\\\\' ( '\\r' )? '\\n' ) ) )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:35:9: ( ' ' | '\\t' | ( '\\\\' ( '\\r' )? '\\n' ) )
            {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:35:9: ( ' ' | '\\t' | ( '\\\\' ( '\\r' )? '\\n' ) )
            int alt5=3;
            switch ( input.LA(1) ) {
            case ' ':
                {
                alt5=1;
                }
                break;
            case '\t':
                {
                alt5=2;
                }
                break;
            case '\\':
                {
                alt5=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }

            switch (alt5) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:35:11: ' '
                    {
                    match(' '); 

                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:36:11: '\\t'
                    {
                    match('\t'); 

                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:37:11: ( '\\\\' ( '\\r' )? '\\n' )
                    {
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:37:11: ( '\\\\' ( '\\r' )? '\\n' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:37:12: '\\\\' ( '\\r' )? '\\n'
                    {
                    match('\\'); 
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:37:17: ( '\\r' )?
                    int alt4=2;
                    int LA4_0 = input.LA(1);

                    if ( (LA4_0=='\r') ) {
                        alt4=1;
                    }
                    switch (alt4) {
                        case 1 :
                            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:37:17: '\\r'
                            {
                            match('\r'); 

                            }
                            break;

                    }

                    match('\n'); 

                    }


                    }
                    break;

            }

            _channel=HIDDEN;

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "WS"

    // $ANTLR start "NEWLINE"
    public final void mNEWLINE() throws RecognitionException {
        try {
            int _type = NEWLINE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:41:9: ( ( '\\r' )? '\\n' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:41:11: ( '\\r' )? '\\n'
            {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:41:11: ( '\\r' )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0=='\r') ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:41:11: '\\r'
                    {
                    match('\r'); 

                    }
                    break;

            }

            match('\n'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "NEWLINE"

    // $ANTLR start "STRING"
    public final void mSTRING() throws RecognitionException {
        try {
            int _type = STRING;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:46:5: ( '\"' ( ESC_SEQ | ~ ( '\\\\' | '\"' ) )* '\"' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:46:8: '\"' ( ESC_SEQ | ~ ( '\\\\' | '\"' ) )* '\"'
            {
            match('\"'); 
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:46:12: ( ESC_SEQ | ~ ( '\\\\' | '\"' ) )*
            loop7:
            do {
                int alt7=3;
                int LA7_0 = input.LA(1);

                if ( (LA7_0=='\\') ) {
                    alt7=1;
                }
                else if ( ((LA7_0>='\u0000' && LA7_0<='!')||(LA7_0>='#' && LA7_0<='[')||(LA7_0>=']' && LA7_0<='\uFFFF')) ) {
                    alt7=2;
                }


                switch (alt7) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:46:14: ESC_SEQ
            	    {
            	    mESC_SEQ(); 

            	    }
            	    break;
            	case 2 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:46:24: ~ ( '\\\\' | '\"' )
            	    {
            	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='!')||(input.LA(1)>='#' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            match('\"'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "STRING"

    // $ANTLR start "NUMBER"
    public final void mNUMBER() throws RecognitionException {
        try {
            int _type = NUMBER;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:8: ( '0' | ( ( '-' )? '1' .. '9' ( DIGIT )* ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0=='0') ) {
                alt10=1;
            }
            else if ( (LA10_0=='-'||(LA10_0>='1' && LA10_0<='9')) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:10: '0'
                    {
                    match('0'); 

                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:16: ( ( '-' )? '1' .. '9' ( DIGIT )* )
                    {
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:16: ( ( '-' )? '1' .. '9' ( DIGIT )* )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:17: ( '-' )? '1' .. '9' ( DIGIT )*
                    {
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:17: ( '-' )?
                    int alt8=2;
                    int LA8_0 = input.LA(1);

                    if ( (LA8_0=='-') ) {
                        alt8=1;
                    }
                    switch (alt8) {
                        case 1 :
                            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:17: '-'
                            {
                            match('-'); 

                            }
                            break;

                    }

                    matchRange('1','9'); 
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:31: ( DIGIT )*
                    loop9:
                    do {
                        int alt9=2;
                        int LA9_0 = input.LA(1);

                        if ( ((LA9_0>='0' && LA9_0<='9')) ) {
                            alt9=1;
                        }


                        switch (alt9) {
                    	case 1 :
                    	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:49:31: DIGIT
                    	    {
                    	    mDIGIT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop9;
                        }
                    } while (true);


                    }


                    }
                    break;

            }
            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "NUMBER"

    // $ANTLR start "TAG"
    public final void mTAG() throws RecognitionException {
        try {
            int _type = TAG;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:51:5: ( LPAREN HEXWORD COMMA HEXWORD RPAREN )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:51:7: LPAREN HEXWORD COMMA HEXWORD RPAREN
            {
            mLPAREN(); 
            mHEXWORD(); 
            mCOMMA(); 
            mHEXWORD(); 
            mRPAREN(); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "TAG"

    // $ANTLR start "LPAREN"
    public final void mLPAREN() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:53:17: ( '(' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:53:19: '('
            {
            match('('); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "LPAREN"

    // $ANTLR start "RPAREN"
    public final void mRPAREN() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:55:17: ( ')' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:55:19: ')'
            {
            match(')'); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "RPAREN"

    // $ANTLR start "DIGIT"
    public final void mDIGIT() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:57:16: ( ( '0' .. '9' ) )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:57:18: ( '0' .. '9' )
            {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:57:18: ( '0' .. '9' )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:57:19: '0' .. '9'
            {
            matchRange('0','9'); 

            }


            }

        }
        finally {
        }
    }
    // $ANTLR end "DIGIT"

    // $ANTLR start "HEXWORD"
    public final void mHEXWORD() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:60:2: ( HEXDIGIT HEXDIGIT HEXDIGIT HEXDIGIT )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:60:4: HEXDIGIT HEXDIGIT HEXDIGIT HEXDIGIT
            {
            mHEXDIGIT(); 
            mHEXDIGIT(); 
            mHEXDIGIT(); 
            mHEXDIGIT(); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "HEXWORD"

    // $ANTLR start "HEXDIGIT"
    public final void mHEXDIGIT() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:63:10: ( ( '0' .. '9' | 'a' .. 'f' | 'A' .. 'F' ) )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:63:12: ( '0' .. '9' | 'a' .. 'f' | 'A' .. 'F' )
            {
            if ( (input.LA(1)>='0' && input.LA(1)<='9')||(input.LA(1)>='A' && input.LA(1)<='F')||(input.LA(1)>='a' && input.LA(1)<='f') ) {
                input.consume();

            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;}


            }

        }
        finally {
        }
    }
    // $ANTLR end "HEXDIGIT"

    // $ANTLR start "ESC_SEQ"
    public final void mESC_SEQ() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:67:5: ( '\\\\' ( 'b' | 't' | 'n' | 'f' | 'r' | '\\\"' | '\\'' | '\\\\' ) | UNICODE_ESC | OCTAL_ESC )
            int alt11=3;
            int LA11_0 = input.LA(1);

            if ( (LA11_0=='\\') ) {
                switch ( input.LA(2) ) {
                case '\"':
                case '\'':
                case '\\':
                case 'b':
                case 'f':
                case 'n':
                case 'r':
                case 't':
                    {
                    alt11=1;
                    }
                    break;
                case 'u':
                    {
                    alt11=2;
                    }
                    break;
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                    {
                    alt11=3;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 11, 1, input);

                    throw nvae;
                }

            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:67:9: '\\\\' ( 'b' | 't' | 'n' | 'f' | 'r' | '\\\"' | '\\'' | '\\\\' )
                    {
                    match('\\'); 
                    if ( input.LA(1)=='\"'||input.LA(1)=='\''||input.LA(1)=='\\'||input.LA(1)=='b'||input.LA(1)=='f'||input.LA(1)=='n'||input.LA(1)=='r'||input.LA(1)=='t' ) {
                        input.consume();

                    }
                    else {
                        MismatchedSetException mse = new MismatchedSetException(null,input);
                        recover(mse);
                        throw mse;}


                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:68:9: UNICODE_ESC
                    {
                    mUNICODE_ESC(); 

                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:69:9: OCTAL_ESC
                    {
                    mOCTAL_ESC(); 

                    }
                    break;

            }
        }
        finally {
        }
    }
    // $ANTLR end "ESC_SEQ"

    // $ANTLR start "OCTAL_ESC"
    public final void mOCTAL_ESC() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:5: ( '\\\\' ( '0' .. '3' ) ( '0' .. '7' ) ( '0' .. '7' ) | '\\\\' ( '0' .. '7' ) ( '0' .. '7' ) | '\\\\' ( '0' .. '7' ) )
            int alt12=3;
            int LA12_0 = input.LA(1);

            if ( (LA12_0=='\\') ) {
                int LA12_1 = input.LA(2);

                if ( ((LA12_1>='0' && LA12_1<='3')) ) {
                    int LA12_2 = input.LA(3);

                    if ( ((LA12_2>='0' && LA12_2<='7')) ) {
                        int LA12_4 = input.LA(4);

                        if ( ((LA12_4>='0' && LA12_4<='7')) ) {
                            alt12=1;
                        }
                        else {
                            alt12=2;}
                    }
                    else {
                        alt12=3;}
                }
                else if ( ((LA12_1>='4' && LA12_1<='7')) ) {
                    int LA12_3 = input.LA(3);

                    if ( ((LA12_3>='0' && LA12_3<='7')) ) {
                        alt12=2;
                    }
                    else {
                        alt12=3;}
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 12, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:9: '\\\\' ( '0' .. '3' ) ( '0' .. '7' ) ( '0' .. '7' )
                    {
                    match('\\'); 
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:14: ( '0' .. '3' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:15: '0' .. '3'
                    {
                    matchRange('0','3'); 

                    }

                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:25: ( '0' .. '7' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:26: '0' .. '7'
                    {
                    matchRange('0','7'); 

                    }

                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:36: ( '0' .. '7' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:74:37: '0' .. '7'
                    {
                    matchRange('0','7'); 

                    }


                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:75:9: '\\\\' ( '0' .. '7' ) ( '0' .. '7' )
                    {
                    match('\\'); 
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:75:14: ( '0' .. '7' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:75:15: '0' .. '7'
                    {
                    matchRange('0','7'); 

                    }

                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:75:25: ( '0' .. '7' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:75:26: '0' .. '7'
                    {
                    matchRange('0','7'); 

                    }


                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:76:9: '\\\\' ( '0' .. '7' )
                    {
                    match('\\'); 
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:76:14: ( '0' .. '7' )
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:76:15: '0' .. '7'
                    {
                    matchRange('0','7'); 

                    }


                    }
                    break;

            }
        }
        finally {
        }
    }
    // $ANTLR end "OCTAL_ESC"

    // $ANTLR start "UNICODE_ESC"
    public final void mUNICODE_ESC() throws RecognitionException {
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:81:5: ( '\\\\' 'u' HEXDIGIT HEXDIGIT HEXDIGIT HEXDIGIT )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:81:9: '\\\\' 'u' HEXDIGIT HEXDIGIT HEXDIGIT HEXDIGIT
            {
            match('\\'); 
            match('u'); 
            mHEXDIGIT(); 
            mHEXDIGIT(); 
            mHEXDIGIT(); 
            mHEXDIGIT(); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "UNICODE_ESC"

    public void mTokens() throws RecognitionException {
        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:8: ( LEFT | RIGHT | COMMA | CONSTRAINS | DELETE | EQUALS | MATCHES | ASSIGN | ECHO | NEW | DESCRIBE | HIDDEN | ID | COMMENT | WS | NEWLINE | STRING | NUMBER | TAG )
        int alt13=19;
        alt13 = dfa13.predict(input);
        switch (alt13) {
            case 1 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:10: LEFT
                {
                mLEFT(); 

                }
                break;
            case 2 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:15: RIGHT
                {
                mRIGHT(); 

                }
                break;
            case 3 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:21: COMMA
                {
                mCOMMA(); 

                }
                break;
            case 4 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:27: CONSTRAINS
                {
                mCONSTRAINS(); 

                }
                break;
            case 5 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:38: DELETE
                {
                mDELETE(); 

                }
                break;
            case 6 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:45: EQUALS
                {
                mEQUALS(); 

                }
                break;
            case 7 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:52: MATCHES
                {
                mMATCHES(); 

                }
                break;
            case 8 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:60: ASSIGN
                {
                mASSIGN(); 

                }
                break;
            case 9 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:67: ECHO
                {
                mECHO(); 

                }
                break;
            case 10 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:72: NEW
                {
                mNEW(); 

                }
                break;
            case 11 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:76: DESCRIBE
                {
                mDESCRIBE(); 

                }
                break;
            case 12 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:85: HIDDEN
                {
                mHIDDEN(); 

                }
                break;
            case 13 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:92: ID
                {
                mID(); 

                }
                break;
            case 14 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:95: COMMENT
                {
                mCOMMENT(); 

                }
                break;
            case 15 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:103: WS
                {
                mWS(); 

                }
                break;
            case 16 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:106: NEWLINE
                {
                mNEWLINE(); 

                }
                break;
            case 17 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:114: STRING
                {
                mSTRING(); 

                }
                break;
            case 18 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:121: NUMBER
                {
                mNUMBER(); 

                }
                break;
            case 19 :
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMLexer.g:1:128: TAG
                {
                mTAG(); 

                }
                break;

        }

    }


    protected DFA13 dfa13 = new DFA13(this);
    static final String DFA13_eotS =
        "\4\uffff\1\24\1\25\2\uffff\4\14\12\uffff\5\14\1\37\2\14\1\42\1\uffff"+
        "\2\14\1\uffff\3\14\1\50\1\14\1\uffff\1\52\1\uffff";
    static final String DFA13_eofS =
        "\53\uffff";
    static final String DFA13_minS =
        "\1\11\3\uffff\1\75\1\61\2\uffff\1\143\2\145\1\151\12\uffff\1\150"+
        "\1\167\1\163\1\144\1\157\1\60\1\143\1\144\1\60\1\uffff\1\162\1\145"+
        "\1\uffff\1\151\1\156\1\142\1\60\1\145\1\uffff\1\60\1\uffff";
    static final String DFA13_maxS =
        "\1\176\3\uffff\1\75\1\71\2\uffff\1\143\2\145\1\151\12\uffff\1\150"+
        "\1\167\1\163\1\144\1\157\1\172\1\143\1\144\1\172\1\uffff\1\162\1"+
        "\145\1\uffff\1\151\1\156\1\142\1\172\1\145\1\uffff\1\172\1\uffff";
    static final String DFA13_acceptS =
        "\1\uffff\1\1\1\2\1\3\2\uffff\1\6\1\7\4\uffff\1\15\1\16\1\17\1\20"+
        "\1\21\1\22\1\23\1\10\1\4\1\5\11\uffff\1\12\2\uffff\1\11\5\uffff"+
        "\1\14\1\uffff\1\13";
    static final String DFA13_specialS =
        "\53\uffff}>";
    static final String[] DFA13_transitionS = {
            "\1\16\1\17\2\uffff\1\17\22\uffff\1\16\1\uffff\1\20\5\uffff\1"+
            "\22\3\uffff\1\3\1\5\1\uffff\1\15\12\21\1\4\2\uffff\1\6\3\uffff"+
            "\32\14\1\1\1\16\1\2\1\uffff\1\14\1\uffff\3\14\1\12\1\10\2\14"+
            "\1\13\5\14\1\11\14\14\3\uffff\1\7",
            "",
            "",
            "",
            "\1\23",
            "\11\21",
            "",
            "",
            "\1\26",
            "\1\27",
            "\1\30",
            "\1\31",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\32",
            "\1\33",
            "\1\34",
            "\1\35",
            "\1\36",
            "\12\14\7\uffff\32\14\4\uffff\1\14\1\uffff\32\14",
            "\1\40",
            "\1\41",
            "\12\14\7\uffff\32\14\4\uffff\1\14\1\uffff\32\14",
            "",
            "\1\43",
            "\1\44",
            "",
            "\1\45",
            "\1\46",
            "\1\47",
            "\12\14\7\uffff\32\14\4\uffff\1\14\1\uffff\32\14",
            "\1\51",
            "",
            "\12\14\7\uffff\32\14\4\uffff\1\14\1\uffff\32\14",
            ""
    };

    static final short[] DFA13_eot = DFA.unpackEncodedString(DFA13_eotS);
    static final short[] DFA13_eof = DFA.unpackEncodedString(DFA13_eofS);
    static final char[] DFA13_min = DFA.unpackEncodedStringToUnsignedChars(DFA13_minS);
    static final char[] DFA13_max = DFA.unpackEncodedStringToUnsignedChars(DFA13_maxS);
    static final short[] DFA13_accept = DFA.unpackEncodedString(DFA13_acceptS);
    static final short[] DFA13_special = DFA.unpackEncodedString(DFA13_specialS);
    static final short[][] DFA13_transition;

    static {
        int numStates = DFA13_transitionS.length;
        DFA13_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA13_transition[i] = DFA.unpackEncodedString(DFA13_transitionS[i]);
        }
    }

    class DFA13 extends DFA {

        public DFA13(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 13;
            this.eot = DFA13_eot;
            this.eof = DFA13_eof;
            this.min = DFA13_min;
            this.max = DFA13_max;
            this.accept = DFA13_accept;
            this.special = DFA13_special;
            this.transition = DFA13_transition;
        }
        public String getDescription() {
            return "1:1: Tokens : ( LEFT | RIGHT | COMMA | CONSTRAINS | DELETE | EQUALS | MATCHES | ASSIGN | ECHO | NEW | DESCRIBE | HIDDEN | ID | COMMENT | WS | NEWLINE | STRING | NUMBER | TAG );";
        }
    }
 

}