package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBBIRuleScanner.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RBBIRuleScanner {

    // ========== ПОЛЯ ==========
    private static final int kStackSize = 100;
    com.ibm.icu.text.RBBIRuleBuilder fRB;
    int fScanIndex;
    int fNextIndex;
    boolean fQuoteMode;
    int fLineNum;
    int fCharNum;
    int fLastChar;
    com.ibm.icu.text.RBBIRuleScanner$RBBIRuleChar field79;
    short[] fStack;
    int fStackPtr;
    com.ibm.icu.text.RBBINode[] fNodeStack;
    int fNodeStackPtr;
    boolean fReverseRule;
    boolean fLookAheadRule;
    boolean fNoChainInRule;
    com.ibm.icu.text.RBBISymbolTable fSymbolTable;
    java.util.HashMap fSetTable;
    com.ibm.icu.text.UnicodeSet[] fRuleSets;
    int fRuleNum;
    int fOptionStart;
    private static java.lang.String gRuleSet_rule_char_pattern;
    private static java.lang.String gRuleSet_name_char_pattern;
    private static java.lang.String gRuleSet_digit_char_pattern;
    private static java.lang.String gRuleSet_name_start_char_pattern;
    private static java.lang.String gRuleSet_white_space_pattern;
    private static java.lang.String kAny;
    static final int chNEL = 133;
    static final int chLS = 8232;

    // ========== МЕТОДЫ ==========

    RBBIRuleScanner(com.ibm.icu.text.RBBIRuleBuilder arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.RBBIRuleScanner$RBBIRuleChar.<init>, java.util.HashMap.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.RBBISymbolTable.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fC, com.ibm.icu.text.RBBIRuleScanner.fStack, com.ibm.icu.text.RBBIRuleScanner.fNodeStack, com.ibm.icu.text.RBBIRuleScanner.fSetTable, com.ibm.icu.text.RBBIRuleScanner.fRuleSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean doParseActions(int arg0) {
        // Байткод инструкций: 793
        // Строковые константы: "rtree", "end of rule", "chain" и еще 8
        // Числовые константы: 66052, 66052, 66062, 66061, 66049 и еще 3
        // Вызовы методов: com.ibm.icu.text.RBBIRuleScanner.pushNewNode, com.ibm.icu.text.RBBIRuleScanner.fixOpStack, java.lang.String.substring, com.ibm.icu.text.RBBISymbolTable.addEntry, java.lang.String.indexOf и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fRuleNum, com.ibm.icu.text.RBBIRuleScanner.fNoChainInRule, com.ibm.icu.text.RBBIRuleScanner.fNodeStack, com.ibm.icu.text.RBBIRuleScanner.fNodeStackPtr, com.ibm.icu.text.RBBINode.fLeftChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void error(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Error ", " at line ", " column "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fLineNum, com.ibm.icu.text.RBBIRuleScanner.fCharNum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fixOpStack(int arg0) {
        // Байткод инструкций: 83
        // Строковые константы: "RBBIRuleScanner.fixOpStack, ba..."
        // Числовые константы: 66049, 66056
        // Вызовы методов: java.io.PrintStream.print, com.ibm.icu.text.RBBIRuleScanner.error и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fNodeStack, com.ibm.icu.text.RBBIRuleScanner.fNodeStackPtr, com.ibm.icu.text.RBBINode.fPrecedence, java.lang.System.out, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void findSetFor(java.lang.String arg0, com.ibm.icu.text.RBBINode arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 91
        // Числовые константы: 1114111
        // Вызовы методов: java.util.HashMap.get, com.ibm.icu.impl.Assert.assrt, java.lang.String.equals, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UTF16.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fSetTable, com.ibm.icu.text.RBBIRuleScanner$RBBISetTableEl.val, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBIRuleScanner.kAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String stripRules(java.lang.String arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.hasBinaryProperty, java.lang.StringBuilder.appendCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int nextCharLL() {
        // Байткод инструкций: 78
        // Числовые константы: 66057
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.moveCodePointOffset, com.ibm.icu.text.RBBIRuleScanner.error и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fNextIndex, com.ibm.icu.text.RBBIRuleScanner.fRB, com.ibm.icu.text.RBBIRuleBuilder.fRules, com.ibm.icu.text.RBBIRuleScanner.fLastChar, com.ibm.icu.text.RBBIRuleScanner.fLineNum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void nextChar(com.ibm.icu.text.RBBIRuleScanner$RBBIRuleChar arg0) {
        // Байткод инструкций: 176
        // Числовые константы: 66050
        // Вызовы методов: com.ibm.icu.text.RBBIRuleScanner.nextCharLL, com.ibm.icu.text.UTF16.charAt, java.lang.StringBuilder.setCharAt, com.ibm.icu.impl.Utility.unescapeAt, com.ibm.icu.text.RBBIRuleScanner.error и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fNextIndex, com.ibm.icu.text.RBBIRuleScanner.fScanIndex, com.ibm.icu.text.RBBIRuleScanner$RBBIRuleChar.fChar, com.ibm.icu.text.RBBIRuleScanner$RBBIRuleChar.fEscaped, com.ibm.icu.text.RBBIRuleScanner.fRB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void parse() {
        // Байткод инструкций: 362
        // Строковые константы: "scan", "char, line, col = ('", "', " и еще 16
        // Числовые константы: 66049, 66049, 66052
        // Вызовы методов: com.ibm.icu.text.RBBIRuleScanner.nextChar, java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fC, com.ibm.icu.text.RBBIRuleParseTable.gRuleParseStateTable, com.ibm.icu.text.RBBIRuleScanner.fRB, com.ibm.icu.text.RBBIRuleBuilder.fDebugEnv, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printNodeStack(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: ".  Dumping node stack...\n"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println, com.ibm.icu.text.RBBINode.printTree
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBIRuleScanner.fNodeStackPtr, com.ibm.icu.text.RBBIRuleScanner.fNodeStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.text.RBBINode pushNewNode(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "RBBIRuleScanner.pushNewNode - ..."
        // Числовые константы: 66049
        // Вызовы методов: java.io.PrintStream.println, com.ibm.icu.text.RBBIRuleScanner.error, com.ibm.icu.text.RBBINode.<init>
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fNodeStackPtr, java.lang.System.out, com.ibm.icu.text.RBBIRuleScanner.fNodeStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void scanSet() {
        // Байткод инструкций: 81
        // Числовые константы: 66063, 66060
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.RBBIRuleScanner.error, com.ibm.icu.text.UnicodeSet.isEmpty, java.text.ParsePosition.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleScanner.fScanIndex, com.ibm.icu.text.RBBIRuleScanner.fRB, com.ibm.icu.text.RBBIRuleBuilder.fRules, com.ibm.icu.text.RBBIRuleScanner.fSymbolTable, com.ibm.icu.text.RBBIRuleScanner.fNextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
