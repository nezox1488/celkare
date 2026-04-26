package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class StringMatcher implements com.ibm.icu.text.UnicodeMatcher, com.ibm.icu.text.UnicodeReplacer {

    // ========== ПОЛЯ ==========
    private java.lang.String pattern;
    private int matchStart;
    private int matchLimit;
    private int segmentNumber;
    private final com.ibm.icu.text.RuleBasedTransliterator$Data data;

    // ========== МЕТОДЫ ==========

    public StringMatcher(java.lang.String arg0, int arg1, com.ibm.icu.text.RuleBasedTransliterator$Data arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.StringMatcher.data, com.ibm.icu.text.StringMatcher.pattern, com.ibm.icu.text.StringMatcher.matchLimit, com.ibm.icu.text.StringMatcher.matchStart, com.ibm.icu.text.StringMatcher.segmentNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringMatcher(java.lang.String arg0, int arg1, int arg2, int arg3, com.ibm.icu.text.RuleBasedTransliterator$Data arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.substring, com.ibm.icu.text.StringMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int matches(com.ibm.icu.text.Replaceable arg0, int[] arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 183
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupMatcher, com.ibm.icu.text.Replaceable.charAt, com.ibm.icu.text.UnicodeMatcher.matches и другие...
        // Доступ к полям: com.ibm.icu.text.StringMatcher.pattern, com.ibm.icu.text.StringMatcher.data, com.ibm.icu.text.StringMatcher.matchStart, com.ibm.icu.text.StringMatcher.matchLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toPattern(boolean arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupMatcher и другие...
        // Доступ к полям: com.ibm.icu.text.StringMatcher.segmentNumber, com.ibm.icu.text.StringMatcher.pattern, com.ibm.icu.text.StringMatcher.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean matchesIndexValue(int arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupMatcher, com.ibm.icu.text.UnicodeMatcher.matchesIndexValue
        // Доступ к полям: com.ibm.icu.text.StringMatcher.pattern, com.ibm.icu.text.StringMatcher.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addMatchSetTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupMatcher, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.text.UnicodeMatcher.addMatchSetTo
        // Доступ к полям: com.ibm.icu.text.StringMatcher.pattern, com.ibm.icu.text.StringMatcher.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int replace(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 33
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.Replaceable.copy, com.ibm.icu.text.Replaceable.replace
        // Доступ к полям: com.ibm.icu.text.StringMatcher.matchStart, com.ibm.icu.text.StringMatcher.matchLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toReplacerPattern(boolean arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "$"
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.impl.Utility.appendNumber, java.lang.StringBuffer.toString
        // Доступ к полям: com.ibm.icu.text.StringMatcher.segmentNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void resetMatch() {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.text.StringMatcher.matchLimit, com.ibm.icu.text.StringMatcher.matchStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addReplacementSetTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
