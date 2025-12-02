// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.cobol.parser;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static org.intellij.sdk.cobol.psi.CobolTypes.*;
import static com.intellij.lang.parser.GeneratedParserUtilBase.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class CobolParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType t, PsiBuilder b) {
    parseLight(t, b);
    return b.getTreeBuilt();
  }

  public void parseLight(IElementType t, PsiBuilder b) {
    boolean r;
    b = adapt_builder_(t, b, this, null);
    Marker m = enter_section_(b, 0, _COLLAPSE_, null);
    r = parse_root_(t, b);
    exit_section_(b, 0, m, t, r, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType t, PsiBuilder b) {
    return parse_root_(t, b, 0);
  }

  static boolean parse_root_(IElementType t, PsiBuilder b, int l) {
    return cobolFile(b, l + 1);
  }

  /* ********************************************************** */
  // DATA DIVISION DOT
  public static boolean DATA_DIVISION(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "DATA_DIVISION")) return false;
    if (!nextTokenIs(b, DATA)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, DATA, DIVISION, DOT);
    exit_section_(b, m, DATA_DIVISION, r);
    return r;
  }

  /* ********************************************************** */
  // LEVEL_NUMBER? IDENTIFIER PIC PICTURE_STRING VALUE NUMBER DOT
  public static boolean DATA_ITEM(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "DATA_ITEM")) return false;
    if (!nextTokenIs(b, "<data item>", IDENTIFIER, LEVEL_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, DATA_ITEM, "<data item>");
    r = DATA_ITEM_0(b, l + 1);
    r = r && consumeTokens(b, 0, IDENTIFIER, PIC, PICTURE_STRING, VALUE, NUMBER, DOT);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // LEVEL_NUMBER?
  private static boolean DATA_ITEM_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "DATA_ITEM_0")) return false;
    consumeToken(b, LEVEL_NUMBER);
    return true;
  }

  /* ********************************************************** */
  // DISPLAY STRING IDENTIFIER? DOT
  public static boolean DISPLAY(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "DISPLAY")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, DISPLAY, "<display>");
    r = DISPLAY(b, l + 1);
    r = r && consumeToken(b, STRING);
    r = r && DISPLAY_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // IDENTIFIER?
  private static boolean DISPLAY_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "DISPLAY_2")) return false;
    consumeToken(b, IDENTIFIER);
    return true;
  }

  /* ********************************************************** */
  // IDENTIFICATION DIVISION DOT
  public static boolean IDENTIFICATION_DIVISION(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "IDENTIFICATION_DIVISION")) return false;
    if (!nextTokenIs(b, IDENTIFICATION)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, IDENTIFICATION, DIVISION, DOT);
    exit_section_(b, m, IDENTIFICATION_DIVISION, r);
    return r;
  }

  /* ********************************************************** */
  // IDENTIFIER DOT
  public static boolean PARAGRAPH(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "PARAGRAPH")) return false;
    if (!nextTokenIs(b, IDENTIFIER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, IDENTIFIER, DOT);
    exit_section_(b, m, PARAGRAPH, r);
    return r;
  }

  /* ********************************************************** */
  // PERFORM IDENTIFIER VARYING IDENTIFIER FROM NUMBER BY NUMBER UNTIL condition
  public static boolean PERFORM_STATEMENT(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "PERFORM_STATEMENT")) return false;
    if (!nextTokenIs(b, PERFORM)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PERFORM, IDENTIFIER, VARYING, IDENTIFIER, FROM, NUMBER, BY, NUMBER, UNTIL);
    r = r && condition(b, l + 1);
    exit_section_(b, m, PERFORM_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // PROCEDURE DIVISION DOT
  public static boolean PROCEDURE_DIVISION(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "PROCEDURE_DIVISION")) return false;
    if (!nextTokenIs(b, PROCEDURE)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PROCEDURE, DIVISION, DOT);
    exit_section_(b, m, PROCEDURE_DIVISION, r);
    return r;
  }

  /* ********************************************************** */
  // PROGRAM_ID DOT IDENTIFIER DOT
  public static boolean PROGRAM_ID_STATEMENT(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "PROGRAM_ID_STATEMENT")) return false;
    if (!nextTokenIs(b, PROGRAM_ID)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PROGRAM_ID, DOT, IDENTIFIER, DOT);
    exit_section_(b, m, PROGRAM_ID_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // STOP RUN DOT
  public static boolean STOP_RUN(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "STOP_RUN")) return false;
    if (!nextTokenIs(b, STOP)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, STOP, RUN, DOT);
    exit_section_(b, m, STOP_RUN, r);
    return r;
  }

  /* ********************************************************** */
  // WORKING_STORAGE SECTION DOT
  public static boolean WORKING_STORAGE_SECTION(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "WORKING_STORAGE_SECTION")) return false;
    if (!nextTokenIs(b, WORKING_STORAGE)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, WORKING_STORAGE, SECTION, DOT);
    exit_section_(b, m, WORKING_STORAGE_SECTION, r);
    return r;
  }

  /* ********************************************************** */
  // line_*
  static boolean cobolFile(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobolFile")) return false;
    while (true) {
      int c = current_position_(b);
      if (!line_(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "cobolFile", c)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // IDENTIFIER EQ NUMBER
  public static boolean condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition")) return false;
    if (!nextTokenIs(b, IDENTIFIER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, IDENTIFIER, EQ, NUMBER);
    exit_section_(b, m, CONDITION, r);
    return r;
  }

  /* ********************************************************** */
  // (LINE_NUMBER statement | statement) (CRLF | <<eof>>)?
  static boolean line_(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line_")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = line__0(b, l + 1);
    r = r && line__1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // LINE_NUMBER statement | statement
  private static boolean line__0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line__0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = line__0_0(b, l + 1);
    if (!r) r = statement(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // LINE_NUMBER statement
  private static boolean line__0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line__0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LINE_NUMBER);
    r = r && statement(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // (CRLF | <<eof>>)?
  private static boolean line__1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line__1")) return false;
    line__1_0(b, l + 1);
    return true;
  }

  // CRLF | <<eof>>
  private static boolean line__1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line__1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CRLF);
    if (!r) r = eof(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // IDENTIFICATION_DIVISION
  //     | PROGRAM_ID_STATEMENT
  //     | DATA_DIVISION
  //     | WORKING_STORAGE_SECTION
  //     | DATA_ITEM
  //     | PROCEDURE_DIVISION
  //     | STOP_RUN
  //     | PARAGRAPH
  //     | PERFORM_STATEMENT
  //     | DISPLAY
  public static boolean statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "statement")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, STATEMENT, "<statement>");
    r = IDENTIFICATION_DIVISION(b, l + 1);
    if (!r) r = PROGRAM_ID_STATEMENT(b, l + 1);
    if (!r) r = DATA_DIVISION(b, l + 1);
    if (!r) r = WORKING_STORAGE_SECTION(b, l + 1);
    if (!r) r = DATA_ITEM(b, l + 1);
    if (!r) r = PROCEDURE_DIVISION(b, l + 1);
    if (!r) r = STOP_RUN(b, l + 1);
    if (!r) r = PARAGRAPH(b, l + 1);
    if (!r) r = PERFORM_STATEMENT(b, l + 1);
    if (!r) r = DISPLAY(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

}
