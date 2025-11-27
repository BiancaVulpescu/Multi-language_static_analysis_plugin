// SimpleElementType.kt
package org.intellij.sdk.language.psi

import com.intellij.psi.tree.IElementType
import org.intellij.sdk.language.SimpleLanguage

class SimpleElementType(debugName: String) : IElementType(debugName, SimpleLanguage)
