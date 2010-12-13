parser grammar EditDCMParser;

options {
	output = AST;
	tokenVocab = EditDCMLexer;
}

tokens {
	CONSTRAINED;
	FORMAT;
	FUNCTION;
	INITIALIZE;
}

@header {
	package org.nrg.dcm.edit;
}
	
script	:	(NEWLINE!* statement)* NEWLINE!* EOF!;

statement
	:	action
	|	constraint action -> ^(CONSTRAINED action constraint)
	|	initialization
	|	description
	;

action	:	assignment | deletion | echo;

constraint
	:	(condition CONSTRAINS!)+
	;
		
assignment
	:	TAG ASSIGN value -> ^(ASSIGN TAG value)
	|	TAG ASSIGN NEW ID -> ^(NEW TAG ID)
	|	TAG ASSIGN NEW ID LEFT termlist RIGHT -> ^(NEW TAG ID termlist)
	;
	
echo	:	ECHO value -> ^(ECHO value)
	|	ECHO
	;

deletion:	DELETE TAG -> ^(DELETE TAG)
	;

initialization
	:	ID ASSIGN value -> ^(INITIALIZE ID value)
	;
	
description
	:	DESCRIBE ID STRING -> ^(DESCRIBE ID STRING)
	|	DESCRIBE ID HIDDEN -> ^(HIDDEN ID)
	|	EXPORT ID STRING   -> ^(EXPORT ID STRING)
	;
	
term	:	STRING
	|	NUMBER
	|	TAG
	|	ID LEFT termlist RIGHT -> ^(FUNCTION ID termlist)
	|	ID
	;
	
termlist 
	:	term (COMMA! term)*
	;
	
value 	:	term
	|	STRING termlist -> ^(FORMAT STRING termlist)
	;
	
condition
	:	TAG EQUALS value -> ^(EQUALS TAG value)
	|	TAG MATCHES value -> ^(MATCHES TAG value)
	;
