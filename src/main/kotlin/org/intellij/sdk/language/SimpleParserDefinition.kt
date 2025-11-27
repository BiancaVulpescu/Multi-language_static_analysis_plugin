package org.intellij.sdk.language

import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.TokenSet
import org.intellij.sdk.language.psi.SimpleTypes
import org.intellij.sdk.language.psi.SimpleTokenSets
import org.intellij.sdk.language.psi.SimpleFile
import org.intellij.sdk.language.parser.SimpleParser

class SimpleParserDefinition : ParserDefinition {
    companion object {
        val FILE = com.intellij.psi.tree.IFileElementType(SimpleLanguage)
    }

    override fun createLexer(project: Project): Lexer = SimpleLexerAdapter()
    override fun createParser(project: Project): PsiParser = SimpleParser()
    override fun getFileNodeType() = FILE

    override fun getCommentTokens(): TokenSet = SimpleTokenSets.COMMENTS
    override fun getWhitespaceTokens(): TokenSet = TokenSet.WHITE_SPACE
    override fun getStringLiteralElements(): TokenSet = TokenSet.EMPTY

    override fun createFile(viewProvider: FileViewProvider): PsiFile = SimpleFile(viewProvider)
    override fun createElement(node: com.intellij.lang.ASTNode): PsiElement =
        SimpleTypes.Factory.createElement(node)
}
