package org.intellij.sdk.cobol.psi

import com.intellij.psi.tree.IElementType
import org.intellij.sdk.cobol.CobolLanguage

class CobolTokenType(debugName: String): IElementType(debugName, CobolLanguage) {
    override fun toString(): String="CobolTokenType.${super.toString()}"
}