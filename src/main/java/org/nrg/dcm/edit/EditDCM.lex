package org.nrg.dcm.edit;

import java_cup.runtime.*;


%%

%class EditDCMLex

%unicode
%line
%column

%public
%final
// %abstract

%cupsym EditDCMSym
%cup
%cupdebug

%init{
	labels.add("UID");
%init}

%yylexthrow{
	LexAnalysisException
%yylexthrow}

%{
	private final StringBuffer string = new StringBuffer();
	
	private Symbol sym(int type) {
		return sym(type, yytext());
	}

	private Symbol sym(int type, Object value) {
		return new Symbol(type, yyline, yycolumn, value);
	}

	private void error(final String message)
	throws LexAnalysisException {
		throw new LexAnalysisException(message, yyline, yycolumn);
	}
	
	private final Label.Table labels = new Label.Table();
	
	public final Label getLabel(final String s) {
		return labels.get(s);
	}
	
	class LexAnalysisException extends Exception {
		private final static long serialVersionUID = 1L;
		LexAnalysisException(final String msg, int line, int col) {
			this(msg, line, col, null);
		}
		LexAnalysisException(final String msg, final int line, final int col, final Throwable e) {
			super(msg + " at line " + line + ", column " + col, e);
		}
	}
%}

HexD = [0-9a-fA-F]

TagStart = "("
TagEnd = ")"
TagSep = ","

InputCharacter = [^\r\n]
LineTerminator = \r|\n|\r\n
Whitespace = [ \t\f]

Comment = "//" {InputCharacter}* {LineTerminator}

%state STRING_LITERAL

%%
<YYINITIAL> {
	/* literals */
	\"			{ string.setLength(0); yybegin(STRING_LITERAL); }
	
	{TagStart}{HexD}{HexD}{HexD}{HexD}{TagSep}{HexD}{HexD}{HexD}{HexD}{TagEnd}	{
		final String tagText = yytext();
		try {
			final StringBuffer parseable = new StringBuffer("0x");
			parseable.append(tagText.substring(1,5));
			parseable.append(tagText.substring(6,10));
			return sym(EditDCMSym.TAG, Integer.decode(parseable.toString()));
		} catch (NumberFormatException e) {
			throw new LexAnalysisException("unable to parse tag", yyline, yycolumn, e);
		}
	}
	
	/* constraint */
	"="			{ return sym(EditDCMSym.EQUALS); }
	"~"			{ return sym(EditDCMSym.MATCHES); }
	":"			{ return sym(EditDCMSym.CONSTRAINS); }
	
	/* assignment */
	":="		{ return sym(EditDCMSym.ASSIGN); }
	"-"			{ return sym(EditDCMSym.DELETE); }
	","			{ return sym(EditDCMSym.ARGSEP); }
	
	/* other operations */
	"echo"		{ return sym(EditDCMSym.ECHO); }
	"new"		{ return sym(EditDCMSym.NEW); }
	
	/* label */
	[a-zA-Z][a-zA-Z0-9_]*		{
									final Label label = labels.get(yytext());
									if (null == label) {
										error("no label " + yytext() + " defined");
									} else {
										return sym(EditDCMSym.LABEL, label);
									}
								}
	
	\\{LineTerminator}			{ /* ignore */ }	/* line continuation */
	{LineTerminator}			{ return sym(EditDCMSym.STATEMENT_END); }
	
	{Comment}					{ return sym(EditDCMSym.STATEMENT_END); }	/* empty statement */
	{Whitespace}				{ /* ignore */ }
}

<STRING_LITERAL> {
  \"                {
  						yybegin(YYINITIAL); 
                     	return sym(EditDCMSym.STRING, string.toString());
                    }
  [^\n\r\"\\]+      { string.append( yytext() ); }
  \\\"              { string.append('\"'); }
  \\                { string.append('\\'); }
  [\n\r]			{ error("newline found inside string literal"); }
}

/* anything else is an error */
.|\n		{ error("bad text (" + yytext() + ")"); }