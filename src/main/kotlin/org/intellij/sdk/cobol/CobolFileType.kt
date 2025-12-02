package org.intellij.sdk.cobol

import com.intellij.openapi.fileTypes.LanguageFileType
import com.intellij.openapi.util.NlsContexts
import com.intellij.openapi.util.NlsSafe
import org.jetbrains.annotations.NonNls
import javax.swing.Icon

class CobolFileType : LanguageFileType(CobolLanguage){
    override fun getName(): String="Cobol File"
    override fun getDescription(): String="Cobol Language File."
    override fun getDefaultExtension(): String="cobol"
    override fun getIcon(): Icon= CobolIcons.FILE

    companion object {val INSTANCE= CobolFileType()}
}