package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBBIRuleBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RBBIRuleBuilder {

    // ========== ПОЛЯ ==========
    java.lang.String fDebugEnv;
    java.lang.String fRules;
    java.lang.StringBuilder fStrippedRules;
    com.ibm.icu.text.RBBIRuleScanner fScanner;
    com.ibm.icu.text.RBBINode[] fTreeRoots;
    static final int fForwardTree = 0;
    static final int fReverseTree = 1;
    static final int fSafeFwdTree = 2;
    static final int fSafeRevTree = 3;
    int fDefaultTree;
    boolean fChainRules;
    boolean fLBCMNoChain;
    boolean fLookAheadHardBreak;
    com.ibm.icu.text.RBBISetBuilder fSetBuilder;
    java.util.List fUSetNodes;
    com.ibm.icu.text.RBBITableBuilder fForwardTable;
    java.util.Map fStatusSets;
    java.util.List fRuleStatusVals;
    static final int U_BRK_ERROR_START = 66048;
    static final int U_BRK_INTERNAL_ERROR = 66049;
    static final int U_BRK_HEX_DIGITS_EXPECTED = 66050;
    static final int U_BRK_SEMICOLON_EXPECTED = 66051;
    static final int U_BRK_RULE_SYNTAX = 66052;
    static final int U_BRK_UNCLOSED_SET = 66053;
    static final int U_BRK_ASSIGN_ERROR = 66054;
    static final int U_BRK_VARIABLE_REDFINITION = 66055;
    static final int U_BRK_MISMATCHED_PAREN = 66056;
    static final int U_BRK_NEW_LINE_IN_QUOTED_STRING = 66057;
    static final int U_BRK_UNDEFINED_VARIABLE = 66058;
    static final int U_BRK_INIT_ERROR = 66059;
    static final int U_BRK_RULE_EMPTY_SET = 66060;
    static final int U_BRK_UNRECOGNIZED_OPTION = 66061;
    static final int U_BRK_MALFORMED_RULE_TAG = 66062;
    static final int U_BRK_MALFORMED_SET = 66063;
    static final int U_BRK_ERROR_LIMIT = 66064;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    RBBIRuleBuilder(java.lang.String arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "rbbi", "rbbi"
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.ibm.icu.impl.ICUDebug.enabled, com.ibm.icu.impl.ICUDebug.value, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBIRuleBuilder.fDefaultTree, com.ibm.icu.text.RBBIRuleBuilder.fStatusSets, com.ibm.icu.text.RBBIRuleBuilder.fDebugEnv, com.ibm.icu.text.RBBIRuleBuilder.fRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final int align8(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void flattenData(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 310
        // Числовые константы: 1114794784, 83886080, 45472, 83886080
        // Вызовы методов: java.io.DataOutputStream.<init>, java.lang.StringBuilder.toString, com.ibm.icu.text.RBBIRuleScanner.stripRules, com.ibm.icu.text.RBBITableBuilder.getTableSize, com.ibm.icu.text.RBBIRuleBuilder.align8 и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleBuilder.fStrippedRules, com.ibm.icu.text.RBBIRuleBuilder.fForwardTable, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBIRuleBuilder.fRuleStatusVals, com.ibm.icu.text.RBBIRuleBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void compileRules(java.lang.String arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.RBBIRuleBuilder.<init>, com.ibm.icu.text.RBBIRuleBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void build(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "states"
        // Вызовы методов: com.ibm.icu.text.RBBIRuleScanner.parse, com.ibm.icu.text.RBBISetBuilder.buildRanges, com.ibm.icu.text.RBBITableBuilder.<init>, com.ibm.icu.text.RBBITableBuilder.buildForwardTable, com.ibm.icu.text.RBBIRuleBuilder.optimizeTables
        // Доступ к полям: com.ibm.icu.text.RBBIRuleBuilder.fScanner, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBIRuleBuilder.fForwardTable, com.ibm.icu.text.RBBIRuleBuilder.fDebugEnv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void optimizeTables() {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.RBBIRuleBuilder$IntPair.<init>, com.ibm.icu.text.RBBITableBuilder.findDuplCharClassFrom, com.ibm.icu.text.RBBISetBuilder.mergeCategories, com.ibm.icu.text.RBBITableBuilder.removeColumn, com.ibm.icu.text.RBBITableBuilder.removeDuplicateStates
        // Доступ к полям: com.ibm.icu.text.RBBIRuleBuilder.fForwardTable, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
