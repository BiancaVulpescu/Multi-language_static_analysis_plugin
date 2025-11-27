package org.intellij.sdk.language.psi

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.psi.FileViewProvider
import org.intellij.sdk.language.SimpleLanguage
import org.intellij.sdk.language.SimpleFileType

class SimpleFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, SimpleLanguage) {
    override fun getFileType() = SimpleFileType.INSTANCE
    override fun toString() = "Simple File"
}
