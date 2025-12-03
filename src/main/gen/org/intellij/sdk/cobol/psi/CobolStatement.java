// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.cobol.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolStatement extends PsiElement {

  @Nullable
  CobolDataDivision getDataDivision();

  @Nullable
  CobolDataItem getDataItem();

  @Nullable
  CobolDisplayStatement getDisplayStatement();

  @Nullable
  CobolIdentificationDivision getIdentificationDivision();

  @Nullable
  CobolParagraph getParagraph();

  @Nullable
  CobolPerformStatement getPerformStatement();

  @Nullable
  CobolProcedureDivision getProcedureDivision();

  @Nullable
  CobolProgramIdStatement getProgramIdStatement();

  @Nullable
  CobolStopRun getStopRun();

  @Nullable
  CobolWorkingStorageSection getWorkingStorageSection();

}
