// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.cobol.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static org.intellij.sdk.cobol.psi.CobolTypes.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import org.intellij.sdk.cobol.psi.*;

public class CobolStatementImpl extends ASTWrapperPsiElement implements CobolStatement {

  public CobolStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolDataDivision getDataDivision() {
    return findChildByClass(CobolDataDivision.class);
  }

  @Override
  @Nullable
  public CobolDataItem getDataItem() {
    return findChildByClass(CobolDataItem.class);
  }

  @Override
  @Nullable
  public CobolDisplayStatement getDisplayStatement() {
    return findChildByClass(CobolDisplayStatement.class);
  }

  @Override
  @Nullable
  public CobolIdentificationDivision getIdentificationDivision() {
    return findChildByClass(CobolIdentificationDivision.class);
  }

  @Override
  @Nullable
  public CobolParagraph getParagraph() {
    return findChildByClass(CobolParagraph.class);
  }

  @Override
  @Nullable
  public CobolPerformStatement getPerformStatement() {
    return findChildByClass(CobolPerformStatement.class);
  }

  @Override
  @Nullable
  public CobolProcedureDivision getProcedureDivision() {
    return findChildByClass(CobolProcedureDivision.class);
  }

  @Override
  @Nullable
  public CobolProgramIdStatement getProgramIdStatement() {
    return findChildByClass(CobolProgramIdStatement.class);
  }

  @Override
  @Nullable
  public CobolStopRun getStopRun() {
    return findChildByClass(CobolStopRun.class);
  }

  @Override
  @Nullable
  public CobolWorkingStorageSection getWorkingStorageSection() {
    return findChildByClass(CobolWorkingStorageSection.class);
  }

}
