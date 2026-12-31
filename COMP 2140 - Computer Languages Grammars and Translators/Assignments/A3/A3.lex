import java_cup.runtime.*;
%%

%implements java_cup.runtime.Scanner
%type Symbol
%function next_token
%class A3Scanner
%eofval{ return null; %eofval}

%state COMMENT

IDENTIFIER = [a-zA-Z][a-zA-Z0-9]*
NUMBER = [0-9]+

%%

<YYINITIAL>"/**"      { yybegin(COMMENT); }
<COMMENT>"**/"        { yybegin(YYINITIAL); }
<COMMENT>.            { }

<YYINITIAL>"+"        { return new Symbol(A3Symbol.PLUS); }
<YYINITIAL>"*"        { return new Symbol(A3Symbol.TIMES); }
<YYINITIAL>"("        { return new Symbol(A3Symbol.LPAREN); }
<YYINITIAL>")"        { return new Symbol(A3Symbol.RPAREN); }
<YYINITIAL>"="        { return new Symbol(A3Symbol.ASSIGN); }
<YYINITIAL>";"        { return new Symbol(A3Symbol.SEMI); }

<YYINITIAL>{NUMBER}   { return new Symbol(A3Symbol.NUMBER); }
<YYINITIAL>{IDENTIFIER} { return new Symbol(A3Symbol.ID); }

<YYINITIAL>\r|\n      { }
<YYINITIAL>[ \t]+     { }

<YYINITIAL>.          { return new Symbol(A3Symbol.error); }
