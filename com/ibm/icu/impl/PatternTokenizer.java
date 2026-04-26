package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/PatternTokenizer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternTokenizer {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.UnicodeSet ignorableCharacters;
    private com.ibm.icu.text.UnicodeSet syntaxCharacters;
    private com.ibm.icu.text.UnicodeSet extraQuotingCharacters;
    private com.ibm.icu.text.UnicodeSet escapeCharacters;
    private boolean usingSlash;
    private boolean usingQuote;
    private transient com.ibm.icu.text.UnicodeSet needingQuoteCharacters;
    private int start;
    private int limit;
    private java.lang.String pattern;
    public static final char SINGLE_QUOTE = 39;
    public static final char BACK_SLASH = 92;
    private static int NO_QUOTE;
    private static int IN_QUOTE;
    public static final int DONE = 0;
    public static final int SYNTAX = 1;
    public static final int LITERAL = 2;
    public static final int BROKEN_QUOTE = 3;
    public static final int BROKEN_ESCAPE = 4;
    public static final int UNKNOWN = 5;
    private static final int AFTER_QUOTE = -1;
    private static final int NONE = 0;
    private static final int START_QUOTE = 1;
    private static final int NORMAL_QUOTE = 2;
    private static final int SLASH_START = 3;
    private static final int HEX = 4;

    // ========== МЕТОДЫ ==========

    public PatternTokenizer() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.ignorableCharacters, com.ibm.icu.impl.PatternTokenizer.syntaxCharacters, com.ibm.icu.impl.PatternTokenizer.extraQuotingCharacters, com.ibm.icu.impl.PatternTokenizer.escapeCharacters, com.ibm.icu.impl.PatternTokenizer.usingSlash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.UnicodeSet getIgnorableCharacters() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.ignorableCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.PatternTokenizer setIgnorableCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.ignorableCharacters, com.ibm.icu.impl.PatternTokenizer.needingQuoteCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getSyntaxCharacters() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.syntaxCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getExtraQuotingCharacters() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.extraQuotingCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.PatternTokenizer setSyntaxCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.syntaxCharacters, com.ibm.icu.impl.PatternTokenizer.needingQuoteCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.PatternTokenizer setExtraQuotingCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.extraQuotingCharacters, com.ibm.icu.impl.PatternTokenizer.needingQuoteCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getEscapeCharacters() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.escapeCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.PatternTokenizer setEscapeCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.escapeCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isUsingQuote() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.usingQuote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.PatternTokenizer setUsingQuote(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.usingQuote, com.ibm.icu.impl.PatternTokenizer.needingQuoteCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isUsingSlash() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.usingSlash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.PatternTokenizer setUsingSlash(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.usingSlash, com.ibm.icu.impl.PatternTokenizer.needingQuoteCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.PatternTokenizer setLimit(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.PatternTokenizer setStart(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.PatternTokenizer setPattern(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.toString, com.ibm.icu.impl.PatternTokenizer.setPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.PatternTokenizer setPattern(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Inconsistent arguments"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.start, com.ibm.icu.impl.PatternTokenizer.limit, com.ibm.icu.impl.PatternTokenizer.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String quoteLiteral(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.toString, com.ibm.icu.impl.PatternTokenizer.quoteLiteral
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String quoteLiteral(java.lang.String arg0) {
        // Байткод инструкций: 177
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.add, java.lang.StringBuffer.<init>, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.needingQuoteCharacters, com.ibm.icu.impl.PatternTokenizer.syntaxCharacters, com.ibm.icu.impl.PatternTokenizer.ignorableCharacters, com.ibm.icu.impl.PatternTokenizer.extraQuotingCharacters, com.ibm.icu.impl.PatternTokenizer.usingSlash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendEscaped(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "\u", "\U"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuffer.append, com.ibm.icu.impl.Utility.hex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String normalize() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.setLength, com.ibm.icu.impl.PatternTokenizer.next, java.lang.StringBuffer.toString, com.ibm.icu.impl.PatternTokenizer.quoteLiteral
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int next(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 252
        // Вызовы методов: com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.append, java.lang.StringBuffer.append, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UTF16.getCharCount и другие...
        // Доступ к полям: com.ibm.icu.impl.PatternTokenizer.start, com.ibm.icu.impl.PatternTokenizer.limit, com.ibm.icu.impl.PatternTokenizer.pattern, com.ibm.icu.impl.PatternTokenizer.usingSlash, com.ibm.icu.impl.PatternTokenizer.ignorableCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
