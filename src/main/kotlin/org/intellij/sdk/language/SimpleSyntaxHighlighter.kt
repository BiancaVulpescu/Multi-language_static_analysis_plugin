package org.intellij.sdk.language

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.TokenType
import org.intellij.sdk.language.psi.SimpleTypes

class SimpleSyntaxHighlighter : SyntaxHighlighterBase() {
    companion object {
        val KEY   = TextAttributesKey.createTextAttributesKey(
            "SIMPLE_KEY", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.KEYWORD
        )
        val SEPARATOR = TextAttributesKey.createTextAttributesKey(
            "SIMPLE_SEPARATOR", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.OPERATION_SIGN
        )
        val VALUE = TextAttributesKey.createTextAttributesKey(
            "SIMPLE_VALUE", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.STRING
        )
        val COMMENT = TextAttributesKey.createTextAttributesKey(
            "SIMPLE_COMMENT", com.intellij.openapi.editor.DefaultLanguageHighlighterColors.LINE_COMMENT
        )
        val BAD_CHARACTER = TextAttributesKey.createTextAttributesKey(
            "SIMPLE_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER
        )
    }

    override fun getHighlightingLexer(): Lexer = SimpleLexerAdapter()

    override fun getTokenHighlights(tokenType: com.intellij.psi.tree.IElementType?) : Array<TextAttributesKey> {
        return when (tokenType) {
            SimpleTypes.KEY       -> arrayOf(KEY)
            SimpleTypes.SEPARATOR -> arrayOf(SEPARATOR)
            SimpleTypes.VALUE     -> arrayOf(VALUE)
            SimpleTypes.COMMENT   -> arrayOf(COMMENT)
            TokenType.BAD_CHARACTER -> arrayOf(BAD_CHARACTER)
            else -> emptyArray()
        }
    }
}
