package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationRuleParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationRuleParser {

    // ========== ПОЛЯ ==========
    static final com.ibm.icu.impl.coll.CollationRuleParser$Position[] POSITION_VALUES;
    static final char POS_LEAD = 65534;
    static final char POS_BASE = 10240;
    private static final int UCOL_DEFAULT = -1;
    private static final int UCOL_OFF = 0;
    private static final int UCOL_ON = 1;
    private static final int STRENGTH_MASK = 15;
    private static final int STARRED_FLAG = 16;
    private static final int OFFSET_SHIFT = 8;
    private static final java.lang.String BEFORE = "[before";
    private final java.lang.StringBuilder rawBuilder;
    private static final java.lang.String[] positions;
    private static final java.lang.String[] gSpecialReorderCodes;
    private static final int U_PARSE_CONTEXT_LEN = 16;
    private com.ibm.icu.text.Normalizer2 nfd;
    private com.ibm.icu.text.Normalizer2 nfc;
    private java.lang.String rules;
    private final com.ibm.icu.impl.coll.CollationData baseData;
    private com.ibm.icu.impl.coll.CollationSettings settings;
    private com.ibm.icu.impl.coll.CollationRuleParser$Sink sink;
    private com.ibm.icu.impl.coll.CollationRuleParser$Importer importer;
    private int ruleIndex;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationRuleParser(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.text.Normalizer2.getNFDInstance, com.ibm.icu.text.Normalizer2.getNFCInstance
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rawBuilder, com.ibm.icu.impl.coll.CollationRuleParser.nfd, com.ibm.icu.impl.coll.CollationRuleParser.nfc, com.ibm.icu.impl.coll.CollationRuleParser.baseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setSink(com.ibm.icu.impl.coll.CollationRuleParser$Sink arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setImporter(com.ibm.icu.impl.coll.CollationRuleParser$Importer arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.importer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void parse(java.lang.String arg0, com.ibm.icu.impl.coll.CollationSettings arg1) throws java.text.ParseException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.parse
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 79
        // Строковые константы: "expected a reset or setting or..."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, com.ibm.icu.impl.coll.CollationRuleParser.parseRuleChain, com.ibm.icu.impl.coll.CollationRuleParser.parseSetting и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rules, com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex, com.ibm.icu.impl.coll.CollationRuleParser.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseRuleChain() throws java.text.ParseException {
        // Байткод инструкций: 92
        // Строковые константы: "reset not followed by a relati...", "reset-before strength differs ...", "reset-before strength followed..."
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.parseResetAndPosition, com.ibm.icu.impl.coll.CollationRuleParser.parseRelationOperator, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.coll.CollationRuleParser.skipComment и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex, com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseResetAndPosition() throws java.text.ParseException {
        // Байткод инструкций: 135
        // Строковые константы: "[before", "[before", "[before" и еще 2
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.skipWhiteSpace, java.lang.String.length, java.lang.String.regionMatches, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex, com.ibm.icu.impl.coll.CollationRuleParser.rules, com.ibm.icu.impl.coll.CollationRuleParser.rawBuilder, com.ibm.icu.impl.coll.CollationRuleParser.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseRelationOperator() {
        // Байткод инструкций: 136
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex, com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void parseRelationStrings(int arg0, int arg1) throws java.text.ParseException {
        // Байткод инструкций: 121
        // Строковые константы: "", "", "in 'prefix|str', prefix and st..." и еще 1
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.parseTailoringString, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.toString, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rawBuilder, com.ibm.icu.impl.coll.CollationRuleParser.rules, com.ibm.icu.impl.coll.CollationRuleParser.nfc, com.ibm.icu.impl.coll.CollationRuleParser.sink, com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseStarredCharacters(int arg0, int arg1) throws java.text.ParseException {
        // Байткод инструкций: 185
        // Строковые константы: "", "missing starred-relation strin...", "starred-relation string is not..." и еще 8
        // Числовые константы: 65533, 65535
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.skipWhiteSpace, com.ibm.icu.impl.coll.CollationRuleParser.parseString, java.lang.StringBuilder.length, com.ibm.icu.impl.coll.CollationRuleParser.setParseError, java.lang.StringBuilder.codePointAt и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rawBuilder, com.ibm.icu.impl.coll.CollationRuleParser.nfd, com.ibm.icu.impl.coll.CollationRuleParser.sink, com.ibm.icu.impl.coll.CollationRuleParser.rules, com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseTailoringString(int arg0, java.lang.StringBuilder arg1) throws java.text.ParseException {
        // Байткод инструкций: 18
        // Строковые константы: "missing relation string"
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.skipWhiteSpace, com.ibm.icu.impl.coll.CollationRuleParser.parseString, java.lang.StringBuilder.length, com.ibm.icu.impl.coll.CollationRuleParser.setParseError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseString(int arg0, java.lang.StringBuilder arg1) throws java.text.ParseException {
        // Байткод инструкций: 165
        // Строковые константы: "quoted literal text missing te...", "backslash escape at the end of...", "string contains an unpaired su..." и еще 1
        // Числовые константы: 65533, 65535
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.coll.CollationRuleParser.isSyntaxChar, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final boolean isSurrogate(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 55296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int parseSpecialPosition(int arg0, java.lang.StringBuilder arg1) throws java.text.ParseException {
        // Байткод инструкций: 96
        // Строковые константы: "top", "variable top", "not a valid special reset posi..."
        // Числовые константы: 65534, 65534, 65534
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.readWords, java.lang.String.charAt, java.lang.StringBuilder.length, java.lang.StringBuilder.toString, java.lang.StringBuilder.setLength и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rawBuilder, com.ibm.icu.impl.coll.CollationRuleParser.rules, com.ibm.icu.impl.coll.CollationRuleParser.positions, com.ibm.icu.impl.coll.CollationRuleParser$Position.LAST_REGULAR, com.ibm.icu.impl.coll.CollationRuleParser$Position.LAST_VARIABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void parseSetting() throws java.text.ParseException {
        // Байткод инструкций: 563
        // Строковые константы: "expected a setting/option at '...", "reorder", "backwards 2" и еще 31
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.readWords, java.lang.StringBuilder.length, com.ibm.icu.impl.coll.CollationRuleParser.setParseError, java.lang.StringBuilder.toString, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex, com.ibm.icu.impl.coll.CollationRuleParser.rawBuilder, com.ibm.icu.impl.coll.CollationRuleParser.rules, com.ibm.icu.impl.coll.CollationRuleParser.settings, com.ibm.icu.impl.coll.CollationRuleParser.baseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseReordering(java.lang.CharSequence arg0) throws java.text.ParseException {
        // Байткод инструкций: 102
        // Строковые константы: "unknown script or reorder code"
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.coll.CollationSettings.resetReordering, java.util.ArrayList.<init>, java.lang.CharSequence.charAt, java.lang.CharSequence.subSequence и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.settings, com.ibm.icu.impl.coll.CollationRuleParser.baseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getReorderCode(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "others"
        // Вызовы методов: java.lang.String.equalsIgnoreCase, com.ibm.icu.lang.UCharacter.getPropertyValueEnum
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.gSpecialReorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getOnOffValue(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "on", "off"
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseUnicodeSet(int arg0, com.ibm.icu.text.UnicodeSet arg1) throws java.text.ParseException {
        // Байткод инструкций: 87
        // Строковые константы: "unbalanced UnicodeSet pattern ...", "not a valid UnicodeSet pattern...", "missing option-terminating ']'..."
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.coll.CollationRuleParser.setParseError, java.lang.String.charAt, java.lang.String.substring, com.ibm.icu.text.UnicodeSet.applyPattern и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readWords(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.StringBuilder.setLength, com.ibm.icu.impl.coll.CollationRuleParser.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.coll.CollationRuleParser.isSyntaxChar и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int skipComment(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setParseError(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.makeParseException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setParseError(java.lang.String arg0, java.lang.Exception arg1) throws java.text.ParseException {
        // Байткод инструкций: 20
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Exception.getMessage, java.lang.StringBuilder.toString, com.ibm.icu.impl.coll.CollationRuleParser.makeParseException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.text.ParseException makeParseException(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRuleParser.appendErrorContext, java.text.ParseException.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String appendErrorContext(java.lang.String arg0) {
        // Байткод инструкций: 90
        // Строковые константы: " at index ", " near ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.charAt, java.lang.Character.isLowSurrogate, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.ruleIndex, com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isSyntaxChar(int arg0) {
        // Байткод инструкций: 33
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int skipWhiteSpace(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRuleParser.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
