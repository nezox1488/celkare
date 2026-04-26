package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliteratorParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliteratorParser {

    // ========== ПОЛЯ ==========
    public java.util.List dataVector;
    public java.util.List idBlockVector;
    private com.ibm.icu.text.RuleBasedTransliterator$Data curData;
    public com.ibm.icu.text.UnicodeSet compoundFilter;
    private int direction;
    private com.ibm.icu.text.TransliteratorParser$ParseData parseData;
    private java.util.List variablesVector;
    private java.util.Map variableNames;
    private java.lang.StringBuffer segmentStandins;
    private java.util.List segmentObjects;
    private char variableNext;
    private char variableLimit;
    private java.lang.String undefinedVariableName;
    private int dotStandIn;
    private static final java.lang.String ID_TOKEN = "::";
    private static final int ID_TOKEN_LEN = 2;
    private static final char VARIABLE_DEF_OP = 61;
    private static final char FORWARD_RULE_OP = 62;
    private static final char REVERSE_RULE_OP = 60;
    private static final char FWDREV_RULE_OP = 126;
    private static final java.lang.String OPERATORS = "=><???";
    private static final java.lang.String HALF_ENDERS = "=><???;";
    private static final char QUOTE = 39;
    private static final char ESCAPE = 92;
    private static final char END_OF_RULE = 59;
    private static final char RULE_COMMENT_CHAR = 35;
    private static final char CONTEXT_ANTE = 123;
    private static final char CONTEXT_POST = 125;
    private static final char CURSOR_POS = 124;
    private static final char CURSOR_OFFSET = 64;
    private static final char ANCHOR_START = 94;
    private static final char KLEENE_STAR = 42;
    private static final char ONE_OR_MORE = 43;
    private static final char ZERO_OR_ONE = 63;
    private static final char DOT = 46;
    private static final java.lang.String DOT_SET = "[^[:Zp:][:Zl:]\r\n$]";
    private static final char SEGMENT_OPEN = 40;
    private static final char SEGMENT_CLOSE = 41;
    private static final char FUNCTION = 38;
    private static final char ALT_REVERSE_RULE_OP = 8592;
    private static final char ALT_FORWARD_RULE_OP = 8594;
    private static final char ALT_FWDREV_RULE_OP = 8596;
    private static final char ALT_FUNCTION = 8710;
    private static com.ibm.icu.text.UnicodeSet ILLEGAL_TOP;
    private static com.ibm.icu.text.UnicodeSet ILLEGAL_SEG;
    private static com.ibm.icu.text.UnicodeSet ILLEGAL_FUNC;

    // ========== МЕТОДЫ ==========

    public TransliteratorParser() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.dotStandIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser$RuleArray.<init>, com.ibm.icu.text.TransliteratorParser.parseRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void parseRules(com.ibm.icu.text.TransliteratorParser$RuleBody arg0, int arg1) {
        // Байткод инструкций: 600
        // Строковые константы: "\n", "::", "Multiple global filters" и еще 4
        // Числовые константы: 61440, 63743
        // Вызовы методов: java.util.ArrayList.<init>, java.util.HashMap.<init>, com.ibm.icu.text.TransliteratorParser$ParseData.<init>, com.ibm.icu.text.TransliteratorParser$RuleBody.reset, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.dataVector, com.ibm.icu.text.TransliteratorParser.idBlockVector, com.ibm.icu.text.TransliteratorParser.curData, com.ibm.icu.text.TransliteratorParser.direction, com.ibm.icu.text.TransliteratorParser.compoundFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseRule(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 409
        // Строковые константы: "=><???", "No operator pos=", "Unquoted operator" и еще 8
        // Вызовы методов: java.lang.StringBuffer.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.TransliteratorParser$RuleHalf.<init>, com.ibm.icu.text.TransliteratorParser$RuleHalf.parse, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.segmentStandins, com.ibm.icu.text.TransliteratorParser.segmentObjects, com.ibm.icu.text.TransliteratorParser.undefinedVariableName, com.ibm.icu.text.TransliteratorParser$RuleHalf.text, com.ibm.icu.text.TransliteratorParser.variableLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setVariableRange(int arg0, int arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Invalid variable range ", ", "
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.IllegalIcuArgumentException.<init>, java.util.List.size
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.curData, com.ibm.icu.text.RuleBasedTransliterator$Data.variablesBase, com.ibm.icu.text.TransliteratorParser.dataVector, com.ibm.icu.text.TransliteratorParser.variableNext, com.ibm.icu.text.TransliteratorParser.variableLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkVariableRange(int arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "Variable range character in ru..."
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser.syntaxError
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.curData, com.ibm.icu.text.RuleBasedTransliterator$Data.variablesBase, com.ibm.icu.text.TransliteratorParser.variableLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pragmaMaximumBackup(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "use maximum backup pragma not ..."
        // Вызовы методов: com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pragmaNormalizeRules(com.ibm.icu.text.Normalizer$Mode arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "use normalize rules pragma not..."
        // Вызовы методов: com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean resemblesPragma(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Строковые константы: "use "
        // Вызовы методов: com.ibm.icu.impl.Utility.parsePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int parsePragma(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "~variable range # #~;", "~maximum backup #~;", "~nfd rules~;" и еще 1
        // Вызовы методов: com.ibm.icu.impl.Utility.parsePattern, com.ibm.icu.text.TransliteratorParser.setVariableRange, com.ibm.icu.text.TransliteratorParser.pragmaMaximumBackup, com.ibm.icu.text.TransliteratorParser.pragmaNormalizeRules и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFD, com.ibm.icu.text.Normalizer.NFC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final void syntaxError(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 26
        // Строковые константы: " in ""
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.TransliteratorParser.ruleEnd, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final int ruleEnd(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Строковые константы: ";"
        // Вызовы методов: com.ibm.icu.impl.Utility.quotedIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final char parseSet(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Private use variables exhauste..."
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, java.lang.RuntimeException.<init>, com.ibm.icu.text.UnicodeSet.compact, com.ibm.icu.text.TransliteratorParser.generateStandInFor
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.parseData, com.ibm.icu.text.TransliteratorParser.variableNext, com.ibm.icu.text.TransliteratorParser.variableLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    char generateStandInFor(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Variable range exhausted"
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.RuntimeException.<init>, java.util.List.add
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.variablesVector, com.ibm.icu.text.TransliteratorParser.curData, com.ibm.icu.text.RuleBasedTransliterator$Data.variablesBase, com.ibm.icu.text.TransliteratorParser.variableNext, com.ibm.icu.text.TransliteratorParser.variableLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getSegmentStandin(int arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Variable range exhausted"
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuffer.setLength, java.lang.StringBuffer.charAt, java.lang.RuntimeException.<init>, java.util.List.add и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.segmentStandins, com.ibm.icu.text.TransliteratorParser.variableNext, com.ibm.icu.text.TransliteratorParser.variableLimit, com.ibm.icu.text.TransliteratorParser.variablesVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setSegmentObject(int arg0, com.ibm.icu.text.StringMatcher arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.List.size, java.util.List.add, com.ibm.icu.text.TransliteratorParser.getSegmentStandin, java.util.List.get, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.segmentObjects, com.ibm.icu.text.TransliteratorParser.curData, com.ibm.icu.text.RuleBasedTransliterator$Data.variablesBase, com.ibm.icu.text.TransliteratorParser.variablesVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    char getDotStandIn() {
        // Байткод инструкций: 17
        // Строковые константы: "[^[:Zp:][:Zl:]\r\n$]"
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.TransliteratorParser.generateStandInFor
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.dotStandIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private void appendVariableDef(java.lang.String arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Private use variables exhauste...", "Undefined variable $"
        // Вызовы методов: java.util.Map.get, java.lang.RuntimeException.<init>, java.lang.StringBuffer.append, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.variableNames, com.ibm.icu.text.TransliteratorParser.undefinedVariableName, com.ibm.icu.text.TransliteratorParser.variableNext, com.ibm.icu.text.TransliteratorParser.variableLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$000(com.ibm.icu.text.TransliteratorParser arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.variableNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.RuleBasedTransliterator$Data access$100(com.ibm.icu.text.TransliteratorParser arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.curData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$200(com.ibm.icu.text.TransliteratorParser arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.variablesVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.UnicodeSet access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.ILLEGAL_TOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$500(com.ibm.icu.text.TransliteratorParser arg0, java.lang.String arg1, java.text.ParsePosition arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser.parseSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static void access$600(com.ibm.icu.text.TransliteratorParser arg0, int arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser.checkVariableRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.UnicodeSet access$700() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.ILLEGAL_SEG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.UnicodeSet access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.ILLEGAL_FUNC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.TransliteratorParser$ParseData access$900(com.ibm.icu.text.TransliteratorParser arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.parseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$1000(com.ibm.icu.text.TransliteratorParser arg0, java.lang.String arg1, java.lang.StringBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser.appendVariableDef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
