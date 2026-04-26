package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/LocaleIDParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LocaleIDParser {

    // ========== ПОЛЯ ==========
    private char[] field4;
    private int index;
    private java.lang.StringBuilder buffer;
    private boolean canonicalize;
    private boolean hadCountry;
    java.util.Map keywords;
    java.lang.String baseName;
    private static final char KEYWORD_SEPARATOR = 64;
    private static final char HYPHEN = 45;
    private static final char KEYWORD_ASSIGN = 61;
    private static final char COMMA = 44;
    private static final char ITEM_SEPARATOR = 59;
    private static final char DOT = 46;
    private static final char UNDERSCORE = 95;
    private static final char DONE = 65535;

    // ========== МЕТОДЫ ==========

    public LocaleIDParser(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocaleIDParser(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.toCharArray, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.id, com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.buffer, com.ibm.icu.impl.LocaleIDParser.canonicalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id, com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void append(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addSeparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getString(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.substring
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void set(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.delete, java.lang.StringBuilder.insert
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void append(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char next() {
        // Байткод инструкций: 26
        // Числовые константы: 65535
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private void skipUntilTerminatorOrIDSeparator() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.isTerminatorOrIDSeparator
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean atTerminator() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.isTerminator
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isTerminator(char arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isTerminatorOrIDSeparator(char arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.isTerminator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean haveExperimentalLanguagePrefix() {
        // Байткод инструкций: 44
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean haveKeywordAssign() {
        // Байткод инструкций: 23
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int parseLanguage() {
        // Байткод инструкций: 61
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.impl.LocaleIDParser.haveExperimentalLanguagePrefix, com.ibm.icu.impl.locale.AsciiUtil.toLower, com.ibm.icu.impl.LocaleIDParser.append, com.ibm.icu.impl.LocaleIDParser.next и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer, com.ibm.icu.impl.LocaleIDParser.id, com.ibm.icu.impl.LocaleIDParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void skipLanguage() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.haveExperimentalLanguagePrefix, com.ibm.icu.impl.LocaleIDParser.skipUntilTerminatorOrIDSeparator
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseScript() {
        // Байткод инструкций: 81
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.atTerminator, java.lang.StringBuilder.length, com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.isTerminatorOrIDSeparator, com.ibm.icu.impl.locale.AsciiUtil.isAlpha и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void skipScript() {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.atTerminator, com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.isTerminatorOrIDSeparator, com.ibm.icu.impl.locale.AsciiUtil.isAlpha
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseCountry() {
        // Байткод инструкций: 105
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.atTerminator, java.lang.StringBuilder.length, com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.isTerminatorOrIDSeparator, com.ibm.icu.impl.LocaleIDParser.addSeparator и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.buffer, com.ibm.icu.impl.LocaleIDParser.hadCountry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void skipCountry() {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.atTerminator, com.ibm.icu.impl.LocaleIDParser.skipUntilTerminatorOrIDSeparator
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.id, com.ibm.icu.impl.LocaleIDParser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseVariant() {
        // Байткод инструкций: 111
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.haveKeywordAssign, com.ibm.icu.impl.LocaleIDParser.addSeparator, com.ibm.icu.impl.locale.AsciiUtil.toUpper и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer, com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.hadCountry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getLanguage() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.reset, com.ibm.icu.impl.LocaleIDParser.parseLanguage, com.ibm.icu.impl.LocaleIDParser.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getScript() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.reset, com.ibm.icu.impl.LocaleIDParser.skipLanguage, com.ibm.icu.impl.LocaleIDParser.parseScript, com.ibm.icu.impl.LocaleIDParser.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCountry() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.reset, com.ibm.icu.impl.LocaleIDParser.skipLanguage, com.ibm.icu.impl.LocaleIDParser.skipScript, com.ibm.icu.impl.LocaleIDParser.parseCountry, com.ibm.icu.impl.LocaleIDParser.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getVariant() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.reset, com.ibm.icu.impl.LocaleIDParser.skipLanguage, com.ibm.icu.impl.LocaleIDParser.skipScript, com.ibm.icu.impl.LocaleIDParser.skipCountry, com.ibm.icu.impl.LocaleIDParser.parseVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getLanguageScriptCountryVariant() {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.reset, com.ibm.icu.impl.LocaleIDParser.parseLanguage, com.ibm.icu.impl.LocaleIDParser.getString, com.ibm.icu.impl.LocaleIDParser.parseScript, com.ibm.icu.impl.LocaleIDParser.parseCountry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBaseName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseBaseName() {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.set, com.ibm.icu.impl.LocaleIDParser.reset, com.ibm.icu.impl.LocaleIDParser.parseLanguage, com.ibm.icu.impl.LocaleIDParser.parseScript, com.ibm.icu.impl.LocaleIDParser.parseCountry
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.baseName, com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getBaseName() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.parseBaseName, com.ibm.icu.impl.LocaleIDParser.getString
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.parseBaseName, com.ibm.icu.impl.LocaleIDParser.parseKeywords, com.ibm.icu.impl.LocaleIDParser.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean setToKeywordStart() {
        // Байткод инструкций: 61
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id, com.ibm.icu.impl.LocaleIDParser.canonicalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDoneOrKeywordAssign(char arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDoneOrItemSeparator(char arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String getKeyword() {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.isDoneOrKeywordAssign, java.lang.String.<init>, java.lang.String.trim, com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getValue() {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.isDoneOrItemSeparator, java.lang.String.<init>, java.lang.String.trim
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.index, com.ibm.icu.impl.LocaleIDParser.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Comparator getKeyComparator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getKeywordMap() {
        // Байткод инструкций: 76
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.setToKeywordStart, com.ibm.icu.impl.LocaleIDParser.getKeyword, java.lang.String.length, com.ibm.icu.impl.LocaleIDParser.next, com.ibm.icu.impl.LocaleIDParser.getValue и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int parseKeywords() {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.impl.LocaleIDParser.getKeywordMap, java.util.Map.isEmpty, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator getKeywords() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.getKeywordMap, java.util.Map.isEmpty, java.util.Map.keySet, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getKeywordValue(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.getKeywordMap, java.util.Map.isEmpty, java.lang.String.trim, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void defaultKeywordValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.setKeywordValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKeywordValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.LocaleIDParser.setKeywordValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setKeywordValue(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 88
        // Строковые константы: "keyword must not be empty", "value must not be empty"
        // Вызовы методов: java.util.Collections.emptyMap, java.lang.String.trim, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.lang.String.length, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.LocaleIDParser.keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
