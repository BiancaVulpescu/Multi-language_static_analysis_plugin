package org.intellij.sdk.cobol

import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet
import org.intellij.sdk.cobol.psi.CobolTypes
import org.intellij.sdk.cobol.psi.CobolTokenSets
import org.intellij.sdk.cobol.psi.CobolFile
import org.intellij.sdk.cobol.parser.CobolParser

class CobolParserDefinition : ParserDefinition {
    companion object {
        val FILE =  com.intellij.psi.tree.IFileElementType(CobolLanguage)
    }

    override fun createLexer(project: Project): Lexer = CobolLexerAdapter()
    override fun createParser(project: Project): PsiParser = CobolParser()
    override fun getFileNodeType(): IFileElementType = FILE

    override fun getCommentTokens(): TokenSet = TokenSet.EMPTY
    override fun getWhitespaceTokens(): TokenSet = CobolTokenSets.WHITE_SPACE
    override fun getStringLiteralElements(): TokenSet = CobolTokenSets.LITERALS

    override fun createFile(viewProvider: FileViewProvider): PsiFile = CobolFile(viewProvider)
    override fun createElement(node: com.intellij.lang.ASTNode): PsiElement =
        CobolTypes.Factory.createElement(node)
}
