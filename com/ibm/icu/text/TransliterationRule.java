package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliterationRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliterationRule {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.StringMatcher anteContext;
    private com.ibm.icu.text.StringMatcher key;
    private com.ibm.icu.text.StringMatcher postContext;
    private com.ibm.icu.text.UnicodeReplacer output;
    private java.lang.String pattern;
    com.ibm.icu.text.UnicodeMatcher[] segments;
    private int anteContextLength;
    private int keyLength;
    byte flags;
    static final int ANCHOR_START = 1;
    static final int ANCHOR_END = 2;
    private final com.ibm.icu.text.RuleBasedTransliterator$Data data;

    // ========== МЕТОДЫ ==========

    public TransliterationRule(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3, int arg4, int arg5, com.ibm.icu.text.UnicodeMatcher[] arg6, boolean arg7, boolean arg8, com.ibm.icu.text.RuleBasedTransliterator$Data arg9) {
        // Байткод инструкций: 195
        // Строковые константы: "Invalid ante context", "Invalid post context", "Invalid cursor position"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, java.lang.IllegalArgumentException.<init>, java.lang.String.substring, com.ibm.icu.text.StringMatcher.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.data, com.ibm.icu.text.TransliterationRule.anteContextLength, com.ibm.icu.text.TransliterationRule.keyLength, com.ibm.icu.text.TransliterationRule.segments, com.ibm.icu.text.TransliterationRule.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAnteContextLength() {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.anteContextLength, com.ibm.icu.text.TransliterationRule.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int getIndexValue() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupMatcher
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.anteContextLength, com.ibm.icu.text.TransliterationRule.pattern, com.ibm.icu.text.TransliterationRule.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final boolean matchesIndexValue(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.UnicodeMatcher.matchesIndexValue
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.key, com.ibm.icu.text.TransliterationRule.postContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean masks(com.ibm.icu.text.TransliterationRule arg0) {
        // Байткод инструкций: 108
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches и другие...
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.pattern, com.ibm.icu.text.TransliterationRule.anteContextLength, com.ibm.icu.text.TransliterationRule.keyLength, com.ibm.icu.text.TransliterationRule.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static final int posBefore(com.ibm.icu.text.Replaceable arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.UTF16.getCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final int posAfter(com.ibm.icu.text.Replaceable arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.UTF16.getCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int matchAndReplace(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 194
        // Вызовы методов: com.ibm.icu.text.StringMatcher.resetMatch, com.ibm.icu.text.TransliterationRule.posBefore, com.ibm.icu.text.StringMatcher.matches, com.ibm.icu.text.TransliterationRule.posAfter, com.ibm.icu.text.UnicodeReplacer.replace и другие...
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.segments, com.ibm.icu.text.Transliterator$Position.contextStart, com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.TransliterationRule.anteContext, com.ibm.icu.text.TransliterationRule.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toRule(boolean arg0) {
        // Байткод инструкций: 101
        // Строковые константы: " > "
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, com.ibm.icu.impl.Utility.appendToRule, com.ibm.icu.text.UnicodeReplacer.toReplacerPattern, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.anteContext, com.ibm.icu.text.TransliterationRule.postContext, com.ibm.icu.text.TransliterationRule.flags, com.ibm.icu.text.TransliterationRule.key, com.ibm.icu.text.TransliterationRule.output
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.TransliterationRule.toRule, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2, com.ibm.icu.text.UnicodeSet arg3) {
        // Байткод инструкций: 93
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupMatcher, com.ibm.icu.text.UnicodeSet.contains и другие...
        // Доступ к полям: com.ibm.icu.text.TransliterationRule.anteContextLength, com.ibm.icu.text.TransliterationRule.keyLength, com.ibm.icu.text.TransliterationRule.pattern, com.ibm.icu.text.TransliterationRule.data, com.ibm.icu.text.TransliterationRule.output
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
