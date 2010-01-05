// $ANTLR 3.2 Sep 23, 2009 12:02:23 /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g 2010-01-05 14:48:29

	package org.nrg.dcm.edit;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;


import org.antlr.runtime.tree.*;

public class EditDCMParser extends Parser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "LEFT", "RIGHT", "COMMA", "CONSTRAINS", "DELETE", "EQUALS", "MATCHES", "ASSIGN", "ECHO", "NEW", "DESCRIBE", "HIDDEN", "ID", "COMMENT", "WS", "NEWLINE", "ESC_SEQ", "STRING", "DIGIT", "NUMBER", "LPAREN", "HEXWORD", "RPAREN", "TAG", "HEXDIGIT", "UNICODE_ESC", "OCTAL_ESC", "CONSTRAINED", "FORMAT", "FUNCTION", "INITIALIZE"
    };
    public static final int FUNCTION=33;
    public static final int CONSTRAINED=31;
    public static final int INITIALIZE=34;
    public static final int HEXWORD=25;
    public static final int UNICODE_ESC=29;
    public static final int NUMBER=23;
    public static final int OCTAL_ESC=30;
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
    public static final int HIDDEN=15;
    public static final int LEFT=4;
    public static final int DESCRIBE=14;
    public static final int ASSIGN=11;
    public static final int FORMAT=32;
    public static final int DIGIT=22;
    public static final int COMMENT=17;
    public static final int CONSTRAINS=7;
    public static final int STRING=21;
    public static final int HEXDIGIT=28;

    // delegates
    // delegators


        public EditDCMParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public EditDCMParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        
    protected TreeAdaptor adaptor = new CommonTreeAdaptor();

    public void setTreeAdaptor(TreeAdaptor adaptor) {
        this.adaptor = adaptor;
    }
    public TreeAdaptor getTreeAdaptor() {
        return adaptor;
    }

    public String[] getTokenNames() { return EditDCMParser.tokenNames; }
    public String getGrammarFileName() { return "/Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g"; }


    public static class script_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "script"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:1: script : ( ( NEWLINE )* statement )* ( NEWLINE )* EOF ;
    public final EditDCMParser.script_return script() throws RecognitionException {
        EditDCMParser.script_return retval = new EditDCMParser.script_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token NEWLINE1=null;
        Token NEWLINE3=null;
        Token EOF4=null;
        EditDCMParser.statement_return statement2 = null;


        Object NEWLINE1_tree=null;
        Object NEWLINE3_tree=null;
        Object EOF4_tree=null;

        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:8: ( ( ( NEWLINE )* statement )* ( NEWLINE )* EOF )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:10: ( ( NEWLINE )* statement )* ( NEWLINE )* EOF
            {
            root_0 = (Object)adaptor.nil();

            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:10: ( ( NEWLINE )* statement )*
            loop2:
            do {
                int alt2=2;
                alt2 = dfa2.predict(input);
                switch (alt2) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:11: ( NEWLINE )* statement
            	    {
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:18: ( NEWLINE )*
            	    loop1:
            	    do {
            	        int alt1=2;
            	        int LA1_0 = input.LA(1);

            	        if ( (LA1_0==NEWLINE) ) {
            	            alt1=1;
            	        }


            	        switch (alt1) {
            	    	case 1 :
            	    	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:18: NEWLINE
            	    	    {
            	    	    NEWLINE1=(Token)match(input,NEWLINE,FOLLOW_NEWLINE_in_script62); 

            	    	    }
            	    	    break;

            	    	default :
            	    	    break loop1;
            	        }
            	    } while (true);

            	    pushFollow(FOLLOW_statement_in_script66);
            	    statement2=statement();

            	    state._fsp--;

            	    adaptor.addChild(root_0, statement2.getTree());

            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:40: ( NEWLINE )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==NEWLINE) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:19:40: NEWLINE
            	    {
            	    NEWLINE3=(Token)match(input,NEWLINE,FOLLOW_NEWLINE_in_script70); 

            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            EOF4=(Token)match(input,EOF,FOLLOW_EOF_in_script74); 

            }

            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "script"

    public static class statement_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "statement"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:21:1: statement : ( action | constraint action -> ^( CONSTRAINED action constraint ) | initialization | description );
    public final EditDCMParser.statement_return statement() throws RecognitionException {
        EditDCMParser.statement_return retval = new EditDCMParser.statement_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        EditDCMParser.action_return action5 = null;

        EditDCMParser.constraint_return constraint6 = null;

        EditDCMParser.action_return action7 = null;

        EditDCMParser.initialization_return initialization8 = null;

        EditDCMParser.description_return description9 = null;


        RewriteRuleSubtreeStream stream_action=new RewriteRuleSubtreeStream(adaptor,"rule action");
        RewriteRuleSubtreeStream stream_constraint=new RewriteRuleSubtreeStream(adaptor,"rule constraint");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:22:2: ( action | constraint action -> ^( CONSTRAINED action constraint ) | initialization | description )
            int alt4=4;
            switch ( input.LA(1) ) {
            case TAG:
                {
                int LA4_1 = input.LA(2);

                if ( (LA4_1==ASSIGN) ) {
                    alt4=1;
                }
                else if ( ((LA4_1>=EQUALS && LA4_1<=MATCHES)) ) {
                    alt4=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 4, 1, input);

                    throw nvae;
                }
                }
                break;
            case DELETE:
            case ECHO:
                {
                alt4=1;
                }
                break;
            case ID:
                {
                alt4=3;
                }
                break;
            case DESCRIBE:
                {
                alt4=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:22:4: action
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_action_in_statement84);
                    action5=action();

                    state._fsp--;

                    adaptor.addChild(root_0, action5.getTree());

                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:23:4: constraint action
                    {
                    pushFollow(FOLLOW_constraint_in_statement89);
                    constraint6=constraint();

                    state._fsp--;

                    stream_constraint.add(constraint6.getTree());
                    pushFollow(FOLLOW_action_in_statement91);
                    action7=action();

                    state._fsp--;

                    stream_action.add(action7.getTree());


                    // AST REWRITE
                    // elements: action, constraint
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 23:22: -> ^( CONSTRAINED action constraint )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:23:25: ^( CONSTRAINED action constraint )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot((Object)adaptor.create(CONSTRAINED, "CONSTRAINED"), root_1);

                        adaptor.addChild(root_1, stream_action.nextTree());
                        adaptor.addChild(root_1, stream_constraint.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:24:4: initialization
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_initialization_in_statement106);
                    initialization8=initialization();

                    state._fsp--;

                    adaptor.addChild(root_0, initialization8.getTree());

                    }
                    break;
                case 4 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:25:4: description
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_description_in_statement111);
                    description9=description();

                    state._fsp--;

                    adaptor.addChild(root_0, description9.getTree());

                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "statement"

    public static class action_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "action"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:28:1: action : ( assignment | deletion | echo );
    public final EditDCMParser.action_return action() throws RecognitionException {
        EditDCMParser.action_return retval = new EditDCMParser.action_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        EditDCMParser.assignment_return assignment10 = null;

        EditDCMParser.deletion_return deletion11 = null;

        EditDCMParser.echo_return echo12 = null;



        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:28:8: ( assignment | deletion | echo )
            int alt5=3;
            switch ( input.LA(1) ) {
            case TAG:
                {
                alt5=1;
                }
                break;
            case DELETE:
                {
                alt5=2;
                }
                break;
            case ECHO:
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
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:28:10: assignment
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_assignment_in_action121);
                    assignment10=assignment();

                    state._fsp--;

                    adaptor.addChild(root_0, assignment10.getTree());

                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:28:23: deletion
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_deletion_in_action125);
                    deletion11=deletion();

                    state._fsp--;

                    adaptor.addChild(root_0, deletion11.getTree());

                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:28:34: echo
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_echo_in_action129);
                    echo12=echo();

                    state._fsp--;

                    adaptor.addChild(root_0, echo12.getTree());

                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "action"

    public static class constraint_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "constraint"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:30:1: constraint : ( condition CONSTRAINS )+ ;
    public final EditDCMParser.constraint_return constraint() throws RecognitionException {
        EditDCMParser.constraint_return retval = new EditDCMParser.constraint_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token CONSTRAINS14=null;
        EditDCMParser.condition_return condition13 = null;


        Object CONSTRAINS14_tree=null;

        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:31:2: ( ( condition CONSTRAINS )+ )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:31:4: ( condition CONSTRAINS )+
            {
            root_0 = (Object)adaptor.nil();

            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:31:4: ( condition CONSTRAINS )+
            int cnt6=0;
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( (LA6_0==TAG) ) {
                    int LA6_1 = input.LA(2);

                    if ( ((LA6_1>=EQUALS && LA6_1<=MATCHES)) ) {
                        alt6=1;
                    }


                }


                switch (alt6) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:31:5: condition CONSTRAINS
            	    {
            	    pushFollow(FOLLOW_condition_in_constraint139);
            	    condition13=condition();

            	    state._fsp--;

            	    adaptor.addChild(root_0, condition13.getTree());
            	    CONSTRAINS14=(Token)match(input,CONSTRAINS,FOLLOW_CONSTRAINS_in_constraint141); 

            	    }
            	    break;

            	default :
            	    if ( cnt6 >= 1 ) break loop6;
                        EarlyExitException eee =
                            new EarlyExitException(6, input);
                        throw eee;
                }
                cnt6++;
            } while (true);


            }

            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "constraint"

    public static class assignment_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "assignment"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:34:1: assignment : ( TAG ASSIGN value -> ^( ASSIGN TAG value ) | TAG ASSIGN NEW ID -> ^( NEW TAG ID ) | TAG ASSIGN NEW ID LEFT termlist RIGHT -> ^( NEW TAG ID termlist ) );
    public final EditDCMParser.assignment_return assignment() throws RecognitionException {
        EditDCMParser.assignment_return retval = new EditDCMParser.assignment_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token TAG15=null;
        Token ASSIGN16=null;
        Token TAG18=null;
        Token ASSIGN19=null;
        Token NEW20=null;
        Token ID21=null;
        Token TAG22=null;
        Token ASSIGN23=null;
        Token NEW24=null;
        Token ID25=null;
        Token LEFT26=null;
        Token RIGHT28=null;
        EditDCMParser.value_return value17 = null;

        EditDCMParser.termlist_return termlist27 = null;


        Object TAG15_tree=null;
        Object ASSIGN16_tree=null;
        Object TAG18_tree=null;
        Object ASSIGN19_tree=null;
        Object NEW20_tree=null;
        Object ID21_tree=null;
        Object TAG22_tree=null;
        Object ASSIGN23_tree=null;
        Object NEW24_tree=null;
        Object ID25_tree=null;
        Object LEFT26_tree=null;
        Object RIGHT28_tree=null;
        RewriteRuleTokenStream stream_NEW=new RewriteRuleTokenStream(adaptor,"token NEW");
        RewriteRuleTokenStream stream_RIGHT=new RewriteRuleTokenStream(adaptor,"token RIGHT");
        RewriteRuleTokenStream stream_ID=new RewriteRuleTokenStream(adaptor,"token ID");
        RewriteRuleTokenStream stream_LEFT=new RewriteRuleTokenStream(adaptor,"token LEFT");
        RewriteRuleTokenStream stream_TAG=new RewriteRuleTokenStream(adaptor,"token TAG");
        RewriteRuleTokenStream stream_ASSIGN=new RewriteRuleTokenStream(adaptor,"token ASSIGN");
        RewriteRuleSubtreeStream stream_termlist=new RewriteRuleSubtreeStream(adaptor,"rule termlist");
        RewriteRuleSubtreeStream stream_value=new RewriteRuleSubtreeStream(adaptor,"rule value");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:35:2: ( TAG ASSIGN value -> ^( ASSIGN TAG value ) | TAG ASSIGN NEW ID -> ^( NEW TAG ID ) | TAG ASSIGN NEW ID LEFT termlist RIGHT -> ^( NEW TAG ID termlist ) )
            int alt7=3;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==TAG) ) {
                int LA7_1 = input.LA(2);

                if ( (LA7_1==ASSIGN) ) {
                    int LA7_2 = input.LA(3);

                    if ( (LA7_2==NEW) ) {
                        int LA7_3 = input.LA(4);

                        if ( (LA7_3==ID) ) {
                            int LA7_5 = input.LA(5);

                            if ( (LA7_5==LEFT) ) {
                                alt7=3;
                            }
                            else if ( (LA7_5==EOF||LA7_5==DELETE||LA7_5==ECHO||LA7_5==DESCRIBE||LA7_5==ID||LA7_5==NEWLINE||LA7_5==TAG) ) {
                                alt7=2;
                            }
                            else {
                                NoViableAltException nvae =
                                    new NoViableAltException("", 7, 5, input);

                                throw nvae;
                            }
                        }
                        else {
                            NoViableAltException nvae =
                                new NoViableAltException("", 7, 3, input);

                            throw nvae;
                        }
                    }
                    else if ( (LA7_2==ID||LA7_2==STRING||LA7_2==NUMBER||LA7_2==TAG) ) {
                        alt7=1;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 7, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 7, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:35:4: TAG ASSIGN value
                    {
                    TAG15=(Token)match(input,TAG,FOLLOW_TAG_in_assignment157);  
                    stream_TAG.add(TAG15);

                    ASSIGN16=(Token)match(input,ASSIGN,FOLLOW_ASSIGN_in_assignment159);  
                    stream_ASSIGN.add(ASSIGN16);

                    pushFollow(FOLLOW_value_in_assignment161);
                    value17=value();

                    state._fsp--;

                    stream_value.add(value17.getTree());


                    // AST REWRITE
                    // elements: value, ASSIGN, TAG
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 35:21: -> ^( ASSIGN TAG value )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:35:24: ^( ASSIGN TAG value )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_ASSIGN.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_TAG.nextNode());
                        adaptor.addChild(root_1, stream_value.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:36:4: TAG ASSIGN NEW ID
                    {
                    TAG18=(Token)match(input,TAG,FOLLOW_TAG_in_assignment176);  
                    stream_TAG.add(TAG18);

                    ASSIGN19=(Token)match(input,ASSIGN,FOLLOW_ASSIGN_in_assignment178);  
                    stream_ASSIGN.add(ASSIGN19);

                    NEW20=(Token)match(input,NEW,FOLLOW_NEW_in_assignment180);  
                    stream_NEW.add(NEW20);

                    ID21=(Token)match(input,ID,FOLLOW_ID_in_assignment182);  
                    stream_ID.add(ID21);



                    // AST REWRITE
                    // elements: NEW, ID, TAG
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 36:22: -> ^( NEW TAG ID )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:36:25: ^( NEW TAG ID )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_NEW.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_TAG.nextNode());
                        adaptor.addChild(root_1, stream_ID.nextNode());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:37:4: TAG ASSIGN NEW ID LEFT termlist RIGHT
                    {
                    TAG22=(Token)match(input,TAG,FOLLOW_TAG_in_assignment197);  
                    stream_TAG.add(TAG22);

                    ASSIGN23=(Token)match(input,ASSIGN,FOLLOW_ASSIGN_in_assignment199);  
                    stream_ASSIGN.add(ASSIGN23);

                    NEW24=(Token)match(input,NEW,FOLLOW_NEW_in_assignment201);  
                    stream_NEW.add(NEW24);

                    ID25=(Token)match(input,ID,FOLLOW_ID_in_assignment203);  
                    stream_ID.add(ID25);

                    LEFT26=(Token)match(input,LEFT,FOLLOW_LEFT_in_assignment205);  
                    stream_LEFT.add(LEFT26);

                    pushFollow(FOLLOW_termlist_in_assignment207);
                    termlist27=termlist();

                    state._fsp--;

                    stream_termlist.add(termlist27.getTree());
                    RIGHT28=(Token)match(input,RIGHT,FOLLOW_RIGHT_in_assignment209);  
                    stream_RIGHT.add(RIGHT28);



                    // AST REWRITE
                    // elements: TAG, ID, termlist, NEW
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 37:42: -> ^( NEW TAG ID termlist )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:37:45: ^( NEW TAG ID termlist )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_NEW.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_TAG.nextNode());
                        adaptor.addChild(root_1, stream_ID.nextNode());
                        adaptor.addChild(root_1, stream_termlist.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "assignment"

    public static class echo_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "echo"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:40:1: echo : ( ECHO value -> ^( ECHO value ) | ECHO );
    public final EditDCMParser.echo_return echo() throws RecognitionException {
        EditDCMParser.echo_return retval = new EditDCMParser.echo_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token ECHO29=null;
        Token ECHO31=null;
        EditDCMParser.value_return value30 = null;


        Object ECHO29_tree=null;
        Object ECHO31_tree=null;
        RewriteRuleTokenStream stream_ECHO=new RewriteRuleTokenStream(adaptor,"token ECHO");
        RewriteRuleSubtreeStream stream_value=new RewriteRuleSubtreeStream(adaptor,"rule value");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:40:6: ( ECHO value -> ^( ECHO value ) | ECHO )
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==ECHO) ) {
                switch ( input.LA(2) ) {
                case STRING:
                case NUMBER:
                    {
                    alt8=1;
                    }
                    break;
                case TAG:
                    {
                    int LA8_3 = input.LA(3);

                    if ( ((LA8_3>=EQUALS && LA8_3<=ASSIGN)) ) {
                        alt8=2;
                    }
                    else if ( (LA8_3==EOF||LA8_3==DELETE||LA8_3==ECHO||LA8_3==DESCRIBE||LA8_3==ID||LA8_3==NEWLINE||LA8_3==TAG) ) {
                        alt8=1;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 8, 3, input);

                        throw nvae;
                    }
                    }
                    break;
                case ID:
                    {
                    int LA8_4 = input.LA(3);

                    if ( (LA8_4==EOF||LA8_4==LEFT||LA8_4==DELETE||LA8_4==ECHO||LA8_4==DESCRIBE||LA8_4==ID||LA8_4==NEWLINE||LA8_4==TAG) ) {
                        alt8=1;
                    }
                    else if ( (LA8_4==ASSIGN) ) {
                        alt8=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 8, 4, input);

                        throw nvae;
                    }
                    }
                    break;
                case EOF:
                case DELETE:
                case ECHO:
                case DESCRIBE:
                case NEWLINE:
                    {
                    alt8=2;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 8, 1, input);

                    throw nvae;
                }

            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }
            switch (alt8) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:40:8: ECHO value
                    {
                    ECHO29=(Token)match(input,ECHO,FOLLOW_ECHO_in_echo232);  
                    stream_ECHO.add(ECHO29);

                    pushFollow(FOLLOW_value_in_echo234);
                    value30=value();

                    state._fsp--;

                    stream_value.add(value30.getTree());


                    // AST REWRITE
                    // elements: value, ECHO
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 40:19: -> ^( ECHO value )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:40:22: ^( ECHO value )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_ECHO.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_value.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:41:4: ECHO
                    {
                    root_0 = (Object)adaptor.nil();

                    ECHO31=(Token)match(input,ECHO,FOLLOW_ECHO_in_echo247); 
                    ECHO31_tree = (Object)adaptor.create(ECHO31);
                    adaptor.addChild(root_0, ECHO31_tree);


                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "echo"

    public static class deletion_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "deletion"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:44:1: deletion : DELETE TAG -> ^( DELETE TAG ) ;
    public final EditDCMParser.deletion_return deletion() throws RecognitionException {
        EditDCMParser.deletion_return retval = new EditDCMParser.deletion_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token DELETE32=null;
        Token TAG33=null;

        Object DELETE32_tree=null;
        Object TAG33_tree=null;
        RewriteRuleTokenStream stream_DELETE=new RewriteRuleTokenStream(adaptor,"token DELETE");
        RewriteRuleTokenStream stream_TAG=new RewriteRuleTokenStream(adaptor,"token TAG");

        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:44:9: ( DELETE TAG -> ^( DELETE TAG ) )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:44:11: DELETE TAG
            {
            DELETE32=(Token)match(input,DELETE,FOLLOW_DELETE_in_deletion256);  
            stream_DELETE.add(DELETE32);

            TAG33=(Token)match(input,TAG,FOLLOW_TAG_in_deletion258);  
            stream_TAG.add(TAG33);



            // AST REWRITE
            // elements: TAG, DELETE
            // token labels: 
            // rule labels: retval
            // token list labels: 
            // rule list labels: 
            // wildcard labels: 
            retval.tree = root_0;
            RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

            root_0 = (Object)adaptor.nil();
            // 44:22: -> ^( DELETE TAG )
            {
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:44:25: ^( DELETE TAG )
                {
                Object root_1 = (Object)adaptor.nil();
                root_1 = (Object)adaptor.becomeRoot(stream_DELETE.nextNode(), root_1);

                adaptor.addChild(root_1, stream_TAG.nextNode());

                adaptor.addChild(root_0, root_1);
                }

            }

            retval.tree = root_0;
            }

            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "deletion"

    public static class initialization_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "initialization"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:47:1: initialization : ID ASSIGN value -> ^( INITIALIZE ID value ) ;
    public final EditDCMParser.initialization_return initialization() throws RecognitionException {
        EditDCMParser.initialization_return retval = new EditDCMParser.initialization_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token ID34=null;
        Token ASSIGN35=null;
        EditDCMParser.value_return value36 = null;


        Object ID34_tree=null;
        Object ASSIGN35_tree=null;
        RewriteRuleTokenStream stream_ID=new RewriteRuleTokenStream(adaptor,"token ID");
        RewriteRuleTokenStream stream_ASSIGN=new RewriteRuleTokenStream(adaptor,"token ASSIGN");
        RewriteRuleSubtreeStream stream_value=new RewriteRuleSubtreeStream(adaptor,"rule value");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:48:2: ( ID ASSIGN value -> ^( INITIALIZE ID value ) )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:48:4: ID ASSIGN value
            {
            ID34=(Token)match(input,ID,FOLLOW_ID_in_initialization277);  
            stream_ID.add(ID34);

            ASSIGN35=(Token)match(input,ASSIGN,FOLLOW_ASSIGN_in_initialization279);  
            stream_ASSIGN.add(ASSIGN35);

            pushFollow(FOLLOW_value_in_initialization281);
            value36=value();

            state._fsp--;

            stream_value.add(value36.getTree());


            // AST REWRITE
            // elements: ID, value
            // token labels: 
            // rule labels: retval
            // token list labels: 
            // rule list labels: 
            // wildcard labels: 
            retval.tree = root_0;
            RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

            root_0 = (Object)adaptor.nil();
            // 48:20: -> ^( INITIALIZE ID value )
            {
                // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:48:23: ^( INITIALIZE ID value )
                {
                Object root_1 = (Object)adaptor.nil();
                root_1 = (Object)adaptor.becomeRoot((Object)adaptor.create(INITIALIZE, "INITIALIZE"), root_1);

                adaptor.addChild(root_1, stream_ID.nextNode());
                adaptor.addChild(root_1, stream_value.nextTree());

                adaptor.addChild(root_0, root_1);
                }

            }

            retval.tree = root_0;
            }

            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "initialization"

    public static class description_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "description"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:51:1: description : ( DESCRIBE ID STRING -> ^( DESCRIBE ID STRING ) | DESCRIBE ID HIDDEN -> ^( HIDDEN ID ) );
    public final EditDCMParser.description_return description() throws RecognitionException {
        EditDCMParser.description_return retval = new EditDCMParser.description_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token DESCRIBE37=null;
        Token ID38=null;
        Token STRING39=null;
        Token DESCRIBE40=null;
        Token ID41=null;
        Token HIDDEN42=null;

        Object DESCRIBE37_tree=null;
        Object ID38_tree=null;
        Object STRING39_tree=null;
        Object DESCRIBE40_tree=null;
        Object ID41_tree=null;
        Object HIDDEN42_tree=null;
        RewriteRuleTokenStream stream_ID=new RewriteRuleTokenStream(adaptor,"token ID");
        RewriteRuleTokenStream stream_HIDDEN=new RewriteRuleTokenStream(adaptor,"token HIDDEN");
        RewriteRuleTokenStream stream_STRING=new RewriteRuleTokenStream(adaptor,"token STRING");
        RewriteRuleTokenStream stream_DESCRIBE=new RewriteRuleTokenStream(adaptor,"token DESCRIBE");

        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:52:2: ( DESCRIBE ID STRING -> ^( DESCRIBE ID STRING ) | DESCRIBE ID HIDDEN -> ^( HIDDEN ID ) )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==DESCRIBE) ) {
                int LA9_1 = input.LA(2);

                if ( (LA9_1==ID) ) {
                    int LA9_2 = input.LA(3);

                    if ( (LA9_2==STRING) ) {
                        alt9=1;
                    }
                    else if ( (LA9_2==HIDDEN) ) {
                        alt9=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 9, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 9, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:52:4: DESCRIBE ID STRING
                    {
                    DESCRIBE37=(Token)match(input,DESCRIBE,FOLLOW_DESCRIBE_in_description303);  
                    stream_DESCRIBE.add(DESCRIBE37);

                    ID38=(Token)match(input,ID,FOLLOW_ID_in_description305);  
                    stream_ID.add(ID38);

                    STRING39=(Token)match(input,STRING,FOLLOW_STRING_in_description307);  
                    stream_STRING.add(STRING39);



                    // AST REWRITE
                    // elements: STRING, ID, DESCRIBE
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 52:23: -> ^( DESCRIBE ID STRING )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:52:26: ^( DESCRIBE ID STRING )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_DESCRIBE.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_ID.nextNode());
                        adaptor.addChild(root_1, stream_STRING.nextNode());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:53:4: DESCRIBE ID HIDDEN
                    {
                    DESCRIBE40=(Token)match(input,DESCRIBE,FOLLOW_DESCRIBE_in_description322);  
                    stream_DESCRIBE.add(DESCRIBE40);

                    ID41=(Token)match(input,ID,FOLLOW_ID_in_description324);  
                    stream_ID.add(ID41);

                    HIDDEN42=(Token)match(input,HIDDEN,FOLLOW_HIDDEN_in_description326);  
                    stream_HIDDEN.add(HIDDEN42);



                    // AST REWRITE
                    // elements: HIDDEN, ID
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 53:23: -> ^( HIDDEN ID )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:53:26: ^( HIDDEN ID )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_HIDDEN.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_ID.nextNode());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "description"

    public static class term_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "term"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:56:1: term : ( STRING | NUMBER | TAG | ID LEFT termlist RIGHT -> ^( FUNCTION ID termlist ) | ID );
    public final EditDCMParser.term_return term() throws RecognitionException {
        EditDCMParser.term_return retval = new EditDCMParser.term_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token STRING43=null;
        Token NUMBER44=null;
        Token TAG45=null;
        Token ID46=null;
        Token LEFT47=null;
        Token RIGHT49=null;
        Token ID50=null;
        EditDCMParser.termlist_return termlist48 = null;


        Object STRING43_tree=null;
        Object NUMBER44_tree=null;
        Object TAG45_tree=null;
        Object ID46_tree=null;
        Object LEFT47_tree=null;
        Object RIGHT49_tree=null;
        Object ID50_tree=null;
        RewriteRuleTokenStream stream_RIGHT=new RewriteRuleTokenStream(adaptor,"token RIGHT");
        RewriteRuleTokenStream stream_ID=new RewriteRuleTokenStream(adaptor,"token ID");
        RewriteRuleTokenStream stream_LEFT=new RewriteRuleTokenStream(adaptor,"token LEFT");
        RewriteRuleSubtreeStream stream_termlist=new RewriteRuleSubtreeStream(adaptor,"rule termlist");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:56:6: ( STRING | NUMBER | TAG | ID LEFT termlist RIGHT -> ^( FUNCTION ID termlist ) | ID )
            int alt10=5;
            switch ( input.LA(1) ) {
            case STRING:
                {
                alt10=1;
                }
                break;
            case NUMBER:
                {
                alt10=2;
                }
                break;
            case TAG:
                {
                alt10=3;
                }
                break;
            case ID:
                {
                int LA10_4 = input.LA(2);

                if ( (LA10_4==LEFT) ) {
                    alt10=4;
                }
                else if ( (LA10_4==EOF||(LA10_4>=RIGHT && LA10_4<=DELETE)||LA10_4==ECHO||LA10_4==DESCRIBE||LA10_4==ID||LA10_4==NEWLINE||LA10_4==TAG) ) {
                    alt10=5;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 10, 4, input);

                    throw nvae;
                }
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }

            switch (alt10) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:56:8: STRING
                    {
                    root_0 = (Object)adaptor.nil();

                    STRING43=(Token)match(input,STRING,FOLLOW_STRING_in_term345); 
                    STRING43_tree = (Object)adaptor.create(STRING43);
                    adaptor.addChild(root_0, STRING43_tree);


                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:57:4: NUMBER
                    {
                    root_0 = (Object)adaptor.nil();

                    NUMBER44=(Token)match(input,NUMBER,FOLLOW_NUMBER_in_term350); 
                    NUMBER44_tree = (Object)adaptor.create(NUMBER44);
                    adaptor.addChild(root_0, NUMBER44_tree);


                    }
                    break;
                case 3 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:58:4: TAG
                    {
                    root_0 = (Object)adaptor.nil();

                    TAG45=(Token)match(input,TAG,FOLLOW_TAG_in_term355); 
                    TAG45_tree = (Object)adaptor.create(TAG45);
                    adaptor.addChild(root_0, TAG45_tree);


                    }
                    break;
                case 4 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:59:4: ID LEFT termlist RIGHT
                    {
                    ID46=(Token)match(input,ID,FOLLOW_ID_in_term360);  
                    stream_ID.add(ID46);

                    LEFT47=(Token)match(input,LEFT,FOLLOW_LEFT_in_term362);  
                    stream_LEFT.add(LEFT47);

                    pushFollow(FOLLOW_termlist_in_term364);
                    termlist48=termlist();

                    state._fsp--;

                    stream_termlist.add(termlist48.getTree());
                    RIGHT49=(Token)match(input,RIGHT,FOLLOW_RIGHT_in_term366);  
                    stream_RIGHT.add(RIGHT49);



                    // AST REWRITE
                    // elements: ID, termlist
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 59:27: -> ^( FUNCTION ID termlist )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:59:30: ^( FUNCTION ID termlist )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot((Object)adaptor.create(FUNCTION, "FUNCTION"), root_1);

                        adaptor.addChild(root_1, stream_ID.nextNode());
                        adaptor.addChild(root_1, stream_termlist.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 5 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:60:4: ID
                    {
                    root_0 = (Object)adaptor.nil();

                    ID50=(Token)match(input,ID,FOLLOW_ID_in_term381); 
                    ID50_tree = (Object)adaptor.create(ID50);
                    adaptor.addChild(root_0, ID50_tree);


                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "term"

    public static class termlist_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "termlist"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:63:1: termlist : term ( COMMA term )* ;
    public final EditDCMParser.termlist_return termlist() throws RecognitionException {
        EditDCMParser.termlist_return retval = new EditDCMParser.termlist_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token COMMA52=null;
        EditDCMParser.term_return term51 = null;

        EditDCMParser.term_return term53 = null;


        Object COMMA52_tree=null;

        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:64:2: ( term ( COMMA term )* )
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:64:4: term ( COMMA term )*
            {
            root_0 = (Object)adaptor.nil();

            pushFollow(FOLLOW_term_in_termlist394);
            term51=term();

            state._fsp--;

            adaptor.addChild(root_0, term51.getTree());
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:64:9: ( COMMA term )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==COMMA) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:64:10: COMMA term
            	    {
            	    COMMA52=(Token)match(input,COMMA,FOLLOW_COMMA_in_termlist397); 
            	    pushFollow(FOLLOW_term_in_termlist400);
            	    term53=term();

            	    state._fsp--;

            	    adaptor.addChild(root_0, term53.getTree());

            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);


            }

            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "termlist"

    public static class value_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "value"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:67:1: value : ( term | STRING termlist -> ^( FORMAT STRING termlist ) );
    public final EditDCMParser.value_return value() throws RecognitionException {
        EditDCMParser.value_return retval = new EditDCMParser.value_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token STRING55=null;
        EditDCMParser.term_return term54 = null;

        EditDCMParser.termlist_return termlist56 = null;


        Object STRING55_tree=null;
        RewriteRuleTokenStream stream_STRING=new RewriteRuleTokenStream(adaptor,"token STRING");
        RewriteRuleSubtreeStream stream_termlist=new RewriteRuleSubtreeStream(adaptor,"rule termlist");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:67:8: ( term | STRING termlist -> ^( FORMAT STRING termlist ) )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==STRING) ) {
                switch ( input.LA(2) ) {
                case EOF:
                case CONSTRAINS:
                case DELETE:
                case ECHO:
                case DESCRIBE:
                case NEWLINE:
                    {
                    alt12=1;
                    }
                    break;
                case TAG:
                    {
                    int LA12_3 = input.LA(3);

                    if ( ((LA12_3>=EQUALS && LA12_3<=ASSIGN)) ) {
                        alt12=1;
                    }
                    else if ( (LA12_3==EOF||(LA12_3>=COMMA && LA12_3<=DELETE)||LA12_3==ECHO||LA12_3==DESCRIBE||LA12_3==ID||LA12_3==NEWLINE||LA12_3==TAG) ) {
                        alt12=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 12, 3, input);

                        throw nvae;
                    }
                    }
                    break;
                case ID:
                    {
                    int LA12_4 = input.LA(3);

                    if ( (LA12_4==ASSIGN) ) {
                        alt12=1;
                    }
                    else if ( (LA12_4==EOF||LA12_4==LEFT||(LA12_4>=COMMA && LA12_4<=DELETE)||LA12_4==ECHO||LA12_4==DESCRIBE||LA12_4==ID||LA12_4==NEWLINE||LA12_4==TAG) ) {
                        alt12=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 12, 4, input);

                        throw nvae;
                    }
                    }
                    break;
                case STRING:
                case NUMBER:
                    {
                    alt12=2;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 12, 1, input);

                    throw nvae;
                }

            }
            else if ( (LA12_0==ID||LA12_0==NUMBER||LA12_0==TAG) ) {
                alt12=1;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:67:10: term
                    {
                    root_0 = (Object)adaptor.nil();

                    pushFollow(FOLLOW_term_in_value414);
                    term54=term();

                    state._fsp--;

                    adaptor.addChild(root_0, term54.getTree());

                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:68:4: STRING termlist
                    {
                    STRING55=(Token)match(input,STRING,FOLLOW_STRING_in_value419);  
                    stream_STRING.add(STRING55);

                    pushFollow(FOLLOW_termlist_in_value421);
                    termlist56=termlist();

                    state._fsp--;

                    stream_termlist.add(termlist56.getTree());


                    // AST REWRITE
                    // elements: termlist, STRING
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 68:20: -> ^( FORMAT STRING termlist )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:68:23: ^( FORMAT STRING termlist )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot((Object)adaptor.create(FORMAT, "FORMAT"), root_1);

                        adaptor.addChild(root_1, stream_STRING.nextNode());
                        adaptor.addChild(root_1, stream_termlist.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "value"

    public static class condition_return extends ParserRuleReturnScope {
        Object tree;
        public Object getTree() { return tree; }
    };

    // $ANTLR start "condition"
    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:71:1: condition : ( TAG EQUALS value -> ^( EQUALS TAG value ) | TAG MATCHES value -> ^( MATCHES TAG value ) );
    public final EditDCMParser.condition_return condition() throws RecognitionException {
        EditDCMParser.condition_return retval = new EditDCMParser.condition_return();
        retval.start = input.LT(1);

        Object root_0 = null;

        Token TAG57=null;
        Token EQUALS58=null;
        Token TAG60=null;
        Token MATCHES61=null;
        EditDCMParser.value_return value59 = null;

        EditDCMParser.value_return value62 = null;


        Object TAG57_tree=null;
        Object EQUALS58_tree=null;
        Object TAG60_tree=null;
        Object MATCHES61_tree=null;
        RewriteRuleTokenStream stream_EQUALS=new RewriteRuleTokenStream(adaptor,"token EQUALS");
        RewriteRuleTokenStream stream_MATCHES=new RewriteRuleTokenStream(adaptor,"token MATCHES");
        RewriteRuleTokenStream stream_TAG=new RewriteRuleTokenStream(adaptor,"token TAG");
        RewriteRuleSubtreeStream stream_value=new RewriteRuleSubtreeStream(adaptor,"rule value");
        try {
            // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:72:2: ( TAG EQUALS value -> ^( EQUALS TAG value ) | TAG MATCHES value -> ^( MATCHES TAG value ) )
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==TAG) ) {
                int LA13_1 = input.LA(2);

                if ( (LA13_1==EQUALS) ) {
                    alt13=1;
                }
                else if ( (LA13_1==MATCHES) ) {
                    alt13=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 13, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }
            switch (alt13) {
                case 1 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:72:4: TAG EQUALS value
                    {
                    TAG57=(Token)match(input,TAG,FOLLOW_TAG_in_condition443);  
                    stream_TAG.add(TAG57);

                    EQUALS58=(Token)match(input,EQUALS,FOLLOW_EQUALS_in_condition445);  
                    stream_EQUALS.add(EQUALS58);

                    pushFollow(FOLLOW_value_in_condition447);
                    value59=value();

                    state._fsp--;

                    stream_value.add(value59.getTree());


                    // AST REWRITE
                    // elements: value, EQUALS, TAG
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 72:21: -> ^( EQUALS TAG value )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:72:24: ^( EQUALS TAG value )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_EQUALS.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_TAG.nextNode());
                        adaptor.addChild(root_1, stream_value.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;
                case 2 :
                    // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:73:4: TAG MATCHES value
                    {
                    TAG60=(Token)match(input,TAG,FOLLOW_TAG_in_condition462);  
                    stream_TAG.add(TAG60);

                    MATCHES61=(Token)match(input,MATCHES,FOLLOW_MATCHES_in_condition464);  
                    stream_MATCHES.add(MATCHES61);

                    pushFollow(FOLLOW_value_in_condition466);
                    value62=value();

                    state._fsp--;

                    stream_value.add(value62.getTree());


                    // AST REWRITE
                    // elements: TAG, value, MATCHES
                    // token labels: 
                    // rule labels: retval
                    // token list labels: 
                    // rule list labels: 
                    // wildcard labels: 
                    retval.tree = root_0;
                    RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.tree:null);

                    root_0 = (Object)adaptor.nil();
                    // 73:22: -> ^( MATCHES TAG value )
                    {
                        // /Users/karchie/src/dicom/DicomEdit/trunk/src/main/antlr3/org/nrg/dcm/edit/EditDCMParser.g:73:25: ^( MATCHES TAG value )
                        {
                        Object root_1 = (Object)adaptor.nil();
                        root_1 = (Object)adaptor.becomeRoot(stream_MATCHES.nextNode(), root_1);

                        adaptor.addChild(root_1, stream_TAG.nextNode());
                        adaptor.addChild(root_1, stream_value.nextTree());

                        adaptor.addChild(root_0, root_1);
                        }

                    }

                    retval.tree = root_0;
                    }
                    break;

            }
            retval.stop = input.LT(-1);

            retval.tree = (Object)adaptor.rulePostProcessing(root_0);
            adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
    	retval.tree = (Object)adaptor.errorNode(input, retval.start, input.LT(-1), re);

        }
        finally {
        }
        return retval;
    }
    // $ANTLR end "condition"

    // Delegated rules


    protected DFA2 dfa2 = new DFA2(this);
    static final String DFA2_eotS =
        "\4\uffff";
    static final String DFA2_eofS =
        "\2\2\2\uffff";
    static final String DFA2_minS =
        "\2\10\2\uffff";
    static final String DFA2_maxS =
        "\2\33\2\uffff";
    static final String DFA2_acceptS =
        "\2\uffff\1\2\1\1";
    static final String DFA2_specialS =
        "\4\uffff}>";
    static final String[] DFA2_transitionS = {
            "\1\3\3\uffff\1\3\1\uffff\1\3\1\uffff\1\3\2\uffff\1\1\7\uffff"+
            "\1\3",
            "\1\3\3\uffff\1\3\1\uffff\1\3\1\uffff\1\3\2\uffff\1\1\7\uffff"+
            "\1\3",
            "",
            ""
    };

    static final short[] DFA2_eot = DFA.unpackEncodedString(DFA2_eotS);
    static final short[] DFA2_eof = DFA.unpackEncodedString(DFA2_eofS);
    static final char[] DFA2_min = DFA.unpackEncodedStringToUnsignedChars(DFA2_minS);
    static final char[] DFA2_max = DFA.unpackEncodedStringToUnsignedChars(DFA2_maxS);
    static final short[] DFA2_accept = DFA.unpackEncodedString(DFA2_acceptS);
    static final short[] DFA2_special = DFA.unpackEncodedString(DFA2_specialS);
    static final short[][] DFA2_transition;

    static {
        int numStates = DFA2_transitionS.length;
        DFA2_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA2_transition[i] = DFA.unpackEncodedString(DFA2_transitionS[i]);
        }
    }

    class DFA2 extends DFA {

        public DFA2(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 2;
            this.eot = DFA2_eot;
            this.eof = DFA2_eof;
            this.min = DFA2_min;
            this.max = DFA2_max;
            this.accept = DFA2_accept;
            this.special = DFA2_special;
            this.transition = DFA2_transition;
        }
        public String getDescription() {
            return "()* loopback of 19:10: ( ( NEWLINE )* statement )*";
        }
    }
 

    public static final BitSet FOLLOW_NEWLINE_in_script62 = new BitSet(new long[]{0x0000000008095100L});
    public static final BitSet FOLLOW_statement_in_script66 = new BitSet(new long[]{0x0000000008095100L});
    public static final BitSet FOLLOW_NEWLINE_in_script70 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_EOF_in_script74 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_action_in_statement84 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_constraint_in_statement89 = new BitSet(new long[]{0x0000000008001100L});
    public static final BitSet FOLLOW_action_in_statement91 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_initialization_in_statement106 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_description_in_statement111 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_assignment_in_action121 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_deletion_in_action125 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_echo_in_action129 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_condition_in_constraint139 = new BitSet(new long[]{0x0000000000000080L});
    public static final BitSet FOLLOW_CONSTRAINS_in_constraint141 = new BitSet(new long[]{0x0000000008000002L});
    public static final BitSet FOLLOW_TAG_in_assignment157 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_ASSIGN_in_assignment159 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_value_in_assignment161 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_TAG_in_assignment176 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_ASSIGN_in_assignment178 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_NEW_in_assignment180 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_ID_in_assignment182 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_TAG_in_assignment197 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_ASSIGN_in_assignment199 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_NEW_in_assignment201 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_ID_in_assignment203 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_LEFT_in_assignment205 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_termlist_in_assignment207 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_RIGHT_in_assignment209 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ECHO_in_echo232 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_value_in_echo234 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ECHO_in_echo247 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_DELETE_in_deletion256 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_TAG_in_deletion258 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ID_in_initialization277 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_ASSIGN_in_initialization279 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_value_in_initialization281 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_DESCRIBE_in_description303 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_ID_in_description305 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_STRING_in_description307 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_DESCRIBE_in_description322 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_ID_in_description324 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_HIDDEN_in_description326 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_term345 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_NUMBER_in_term350 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_TAG_in_term355 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ID_in_term360 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_LEFT_in_term362 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_termlist_in_term364 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_RIGHT_in_term366 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ID_in_term381 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_term_in_termlist394 = new BitSet(new long[]{0x0000000000000042L});
    public static final BitSet FOLLOW_COMMA_in_termlist397 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_term_in_termlist400 = new BitSet(new long[]{0x0000000000000042L});
    public static final BitSet FOLLOW_term_in_value414 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_value419 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_termlist_in_value421 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_TAG_in_condition443 = new BitSet(new long[]{0x0000000000000200L});
    public static final BitSet FOLLOW_EQUALS_in_condition445 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_value_in_condition447 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_TAG_in_condition462 = new BitSet(new long[]{0x0000000000000400L});
    public static final BitSet FOLLOW_MATCHES_in_condition464 = new BitSet(new long[]{0x0000000008A10000L});
    public static final BitSet FOLLOW_value_in_condition466 = new BitSet(new long[]{0x0000000000000002L});

}