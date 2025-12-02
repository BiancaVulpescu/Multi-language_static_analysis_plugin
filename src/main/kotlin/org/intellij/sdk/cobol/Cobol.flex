package org.intellij.sdk.cobol;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import org.intellij.sdk.cobol.psi.CobolTypes;
import com.intellij.psi.TokenType;

%%

%class CobolLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{  return;
%eof}
%state AFTER_LINENUMBER
%state AFTER_PIC


CRLF = \r|\n|\r\n
WHITE_SPACE = [ \t\f]+
DIGIT = [0-9]
NUMBER = {DIGIT}+
LINE_NUMBER = {DIGIT}{DIGIT}
LEVEL_NUMBER = ([0]?[1-9]|[1-4][0-9]|66|77|88)
IDENTIFIER = [A-Za-z][A-Za-z0-9\-]*
SINGLE_QUOTE = '\''
STRING = {SINGLE_QUOTE}([^\'\n\r]|{SINGLE_QUOTE}{SINGLE_QUOTE})*{SINGLE_QUOTE}
//PICTURE_CHAR = [ABEGPSVXZabegpsvxz90\+\-\*\$]|CR|DB
PIC_DIGIT = [90]
PIC_LETTER = [ABEGPSVXZabegpsvxz]
PIC_SYMBOL = [\+\-\*\$]
PIC_SPECIAL = CR|DB
PICTURE_CHAR = {PIC_DIGIT}|{PIC_LETTER}|{PIC_SYMBOL}|{PIC_SPECIAL}
REPEAT = "\("{NUMBER}"\)"
PUNCT = [\/,.;]
// Picture string must have either: repetition "(n)", punctuation, or 2+ chars
PICTURE_STRING = ({PIC_LETTER}|{PIC_SYMBOL}|{PIC_SPECIAL}){PICTURE_CHAR}*({REPEAT})?({PUNCT}{PICTURE_CHAR}+({REPEAT})?)* | {PIC_DIGIT}+{REPEAT}({PICTURE_CHAR}*({REPEAT})?)*({PUNCT}{PICTURE_CHAR}+({REPEAT})?)* | {PIC_DIGIT}{PIC_DIGIT}+({REPEAT})?({PUNCT}{PICTURE_CHAR}+({REPEAT})?)*
//PICTURE_STRING = ({PICTURE_CHAR}+{REPEAT}?)+({PUNCT}({PICTURE_CHAR}+{REPEAT}?)+)*

NUMERIC_LITERAL = [\+\-]?([0-9]*\.[0-9]+|[0-9]+)
%%

^{LINE_NUMBER} {
    yybegin(AFTER_LINENUMBER);
    return CobolTypes.LINE_NUMBER;
}

<AFTER_LINENUMBER>{WHITE_SPACE}+ {
    return TokenType.WHITE_SPACE;
}

<AFTER_LINENUMBER>{LEVEL_NUMBER} {
    yybegin(YYINITIAL);
    return CobolTypes.LEVEL_NUMBER;
}

<AFTER_LINENUMBER>{CRLF} {
    yybegin(YYINITIAL);
    return CobolTypes.CRLF;
}

<AFTER_LINENUMBER>. {
    yypushback(1);
    yybegin(YYINITIAL);
}

{CRLF}                              { return CobolTypes.CRLF; }
{WHITE_SPACE}                       { return TokenType.WHITE_SPACE; }

[Ii][Dd][Ee][Nn][Tt][Ii][Ff][Ii][Cc][Aa][Tt][Ii][Oo][Nn] { return CobolTypes.IDENTIFICATION; }
[Dd][Ii][Vv][Ii][Ss][Ii][Oo][Nn]   { return CobolTypes.DIVISION; }
[Pp][Rr][Oo][Gg][Rr][Aa][Mm]"-"[Ii][Dd]   { return CobolTypes.PROGRAM_ID; }
[Dd][Aa][Tt][Aa]                    { return CobolTypes.DATA; }
[Ww][Oo][Rr][Kk][Ii][Nn][Gg]"-"[Ss][Tt][Oo][Rr][Aa][Gg][Ee] { return CobolTypes.WORKING_STORAGE; }
[Ss][Ee][Cc][Tt][Ii][Oo][Nn]       { return CobolTypes.SECTION; }
[Pp][Ii][Cc]                        { yybegin(AFTER_PIC);  return CobolTypes.PIC; }
[Vv][Aa][Ll][Uu][Ee]                { return CobolTypes.VALUE; }
[Pp][Rr][Oo][Cc][Ee][Dd][Uu][Rr][Ee] { return CobolTypes.PROCEDURE; }
[Pp][Ee][Rr][Ff][Oo][Rr][Mm]       { return CobolTypes.PERFORM; }
[Vv][Aa][Rr][Yy][Ii][Nn][Gg]       { return CobolTypes.VARYING; }
[Ff][Rr][Oo][Mm]                    { return CobolTypes.FROM; }
[Bb][Yy]                            { return CobolTypes.BY; }
[Uu][Nn][Tt][Ii][Ll]                { return CobolTypes.UNTIL; }
[Dd][Ii][Ss][Pp][Ll][Aa][Yy]       { return CobolTypes.DISPLAY; }
[Ss][Tt][Oo][Pp]                    { return CobolTypes.STOP; }
[Rr][Uu][Nn]                        { return CobolTypes.RUN; }

"."                                 { return CobolTypes.DOT; }
"="                                 { return CobolTypes.EQ; }

{STRING}                            { return CobolTypes.STRING; }

// Picture string only matches in AFTER_PIC state because i got this error CobolTokenType.NUMBER expected, got '0':5
<AFTER_PIC>{WHITE_SPACE}+           { return TokenType.WHITE_SPACE; }
<AFTER_PIC>{PICTURE_STRING}         { yybegin(YYINITIAL); return CobolTypes.PICTURE_STRING; }

{NUMERIC_LITERAL}                   { return CobolTypes.NUMBER; }
{IDENTIFIER}                        { return CobolTypes.IDENTIFIER; }

[^]                                 { return TokenType.BAD_CHARACTER; }
