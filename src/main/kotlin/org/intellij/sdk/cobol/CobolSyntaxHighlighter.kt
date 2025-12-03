package org.intellij.sdk.cobol

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.TokenType
import org.intellij.sdk.cobol.psi.CobolTypes

class CobolSyntaxHighlighter : SyntaxHighlighterBase() {
    companion object {
        val KEYWORD   = TextAttributesKey.createTextAttributesKey(
            "COBOL_KEYWORD", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.KEYWORD
        )
        val IDENT = TextAttributesKey.createTextAttributesKey(
            "COBOL_IDENTIFIER", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.IDENTIFIER
        )
        val STRING = TextAttributesKey.createTextAttributesKey(
            "COBOL_STRING", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.STRING
        )
        val NUMBER = TextAttributesKey.createTextAttributesKey(
            "COBOL_NUMBER", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.NUMBER
        )
        val BAD_CHARACTER = TextAttributesKey.createTextAttributesKey(
            "COBOL_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER
        )
        val OPERATOR= TextAttributesKey.createTextAttributesKey(
            "COBOL_OPERATOR", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.OPERATION_SIGN
        )
        private val KEYWORDS = setOf(
            CobolTypes.IDENTIFICATION,
            CobolTypes.DIVISION,
            CobolTypes.PROGRAM_ID,
            CobolTypes.DATA,
            CobolTypes.WORKING_STORAGE,
            CobolTypes.SECTION,
            CobolTypes.PIC,
            CobolTypes.VALUE,
            CobolTypes.PROCEDURE,
            CobolTypes.PERFORM,
            CobolTypes.VARYING,
            CobolTypes.FROM,
            CobolTypes.BY,
            CobolTypes.UNTIL,
            CobolTypes.DISPLAY,
            CobolTypes.STOP,
            CobolTypes.RUN
        )
    }

    override fun getHighlightingLexer(): Lexer = CobolLexerAdapter()

    override fun getTokenHighlights(tokenType: com.intellij.psi.tree.IElementType?) : Array<TextAttributesKey> {
        if (tokenType in KEYWORDS) {
            return arrayOf(KEYWORD)
        }
        return when (tokenType) {
            CobolTypes.IDENTIFIER     -> arrayOf(IDENT)
            CobolTypes.LEVEL_NUMBER   -> arrayOf(NUMBER)
            CobolTypes.LINE_NUMBER    -> arrayOf(NUMBER)
            CobolTypes.STRING          -> arrayOf(STRING)
            CobolTypes.NUMBER          -> arrayOf(NUMBER)
            CobolTypes.PICTURE_STRING  -> arrayOf(STRING)
            CobolTypes.EQ              -> arrayOf(OPERATOR)
            TokenType.BAD_CHARACTER    -> arrayOf(BAD_CHARACTER)

            else -> emptyArray()
        }
    }
}
