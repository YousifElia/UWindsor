import java.io.*;

%%
%class A2
%unicode
%integer
%line
%state COMMENT

%{
int numbers = 0, comments = 0, quotedString = 0, identifiers = 0;

public static void main(String argv[]) throws java.io.IOException {

    A2 yy = new A2(new FileInputStream(new File("A2.input")));

    while (yy.yylex() >= 0) {}

    FileWriter fw = new FileWriter("A2.output");
fw.write("numbers: " + yy.numbers + "\n" +
         "comments: " + yy.comments + "\n" +
         "lines: " + yy.yyline + "\n" +
         "quotedString: " + yy.quotedString + "\n" +
         "identifiers: " + yy.identifiers + "\n");
    fw.close();
}
%}

DIGIT  = [0-9]
LETTER = [a-zA-Z]
ID     = [a-zA-Z][a-zA-Z0-9]*

NUMBER = {DIGIT}+(\.{DIGIT}+)?

%%
<YYINITIAL>"/**"               { comments++; yybegin(COMMENT); }
<COMMENT>"**/"                 { yybegin(YYINITIAL); }
<COMMENT>.|\n|\r               { }

<YYINITIAL>{NUMBER}            { numbers++; }
<YYINITIAL>"\""[^\"\n]*"\""    { quotedString++; }
<YYINITIAL>"'"[^'\n]*"'"       { quotedString++; }

<YYINITIAL>"if"|"then"|"else"|"end"|"repeat"|"until"|"read"|"write"|"BEGIN"|"END"|"MAIN" { }

<YYINITIAL>[a-zA-Z][a-zA-Z0-9]* { identifiers++; }