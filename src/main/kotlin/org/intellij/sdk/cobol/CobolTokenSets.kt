package org.intellij.sdk.cobol.psi
import com.intellij.psi.TokenType
import com.intellij.psi.tree.TokenSet

object CobolTokenSets {
    val KEYWORDS: TokenSet = TokenSet.create(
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

    val LITERALS: TokenSet = TokenSet.create(
        CobolTypes.STRING,
        CobolTypes.NUMBER,
        CobolTypes.PICTURE_STRING
    )

    val IDENTIFIERS: TokenSet = TokenSet.create(
        CobolTypes.IDENTIFIER
    )

    val WHITE_SPACE: TokenSet = TokenSet.create(
        TokenType.WHITE_SPACE
    )
}
