package org.intellij.sdk.cobol.psi

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.psi.FileViewProvider
import org.intellij.sdk.cobol.CobolLanguage
import org.intellij.sdk.cobol.CobolFileType
import org.intellij.sdk.language.SimpleFileType
import org.intellij.sdk.language.SimpleLanguage

class CobolFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, CobolLanguage) {
    override fun getFileType() = CobolFileType.INSTANCE
    override fun toString() = "Cobol File"
}

