// SimpleTokenType.kt
package org.intellij.sdk.language.psi

import com.intellij.psi.tree.IElementType
import org.intellij.sdk.language.SimpleLanguage

class SimpleTokenType(debugName: String) : IElementType(debugName, SimpleLanguage) {
    override fun toString(): String = "SimpleTokenType.${super.toString()}"
}
