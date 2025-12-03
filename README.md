# Multi-language Static Analysis Plugin

A minimal IntelliJ IDEA plugin with custom COBOL language support

## Overview

This project is an IntelliJ IDEA plugin that adds basic support for a small subset of the COBOL language. The plugin follows the steps from the first five chapters of the IntelliJ Custom Language Tutorial and applies them to a simple COBOL grammar.

The goal of the plugin is to show how to:
-Define a custom language
-Register a file type
-Create a lexer
-Create a parser
-Build PSI elements
-Add basic syntax highlighting
-The project also includes a minimal COBOL example and a grammar able to parse it.

## Features
 ### Custom COBOL Language
The plugin introduces a small, simplified COBOL language that can parse a minimal subset of COBOL syntax.
This includes:
-COBOL divisions
-Paragraphs
-PERFORM statements
-DISPLAY statements
-Line numbers (which are treated as part of the code)
  ### COBOL File Type
The plugin registers .cobol as the default extension for COBOL files, with its own icon and language settings.
 ### Lexer
A custom lexer created with Grammar-Kit tokenizes keywords, identifiers, numbers, strings, operators, and punctuation following the simplified grammar.
 ### Parser & PSI
A parser generated from the provided COBOL grammar builds a PSI tree for COBOL files.
This makes it possible to navigate COBOL code, read PSI elements, and later extend the plugin with more features such as inspections or code folding.
 ### Syntax Highlighting
The plugin provides simple, clear syntax highlighting for:
-Keywords (e.g., IDENTIFICATION, DIVISION, DISPLAY, PERFORM)
-Paragraph names
-Numbers and line numbers
-Strings
-Operators and punctuation

## Example COBOL Program Supported by the Parser
01 IDENTIFICATION DIVISION.
02 PROGRAM-ID. HELLO.
03 DATA DIVISION.
04 WORKING-STORAGE SECTION.
05 01 WS-A PIC 9(2) VALUE 0.
06 PROCEDURE DIVISION.
07 A-PARA.
08 PERFORM B-PARA VARYING WS-A FROM 2 BY 2 UNTIL WS-A=12.
09 STOP RUN.
10 B-PARA.
11 DISPLAY 'B-PARA ' WS-A.
12 DISPLAY 'B-PARA'.
