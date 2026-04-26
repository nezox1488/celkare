package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnescapeTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class UnescapeTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    private char[] spec;
    private static final char END = 65535;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 36
        // Строковые константы: "Hex-Any/Unicode", "Hex-Any/Java", "Hex-Any/C" и еще 4
        // Вызовы методов: com.ibm.icu.text.UnescapeTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory, com.ibm.icu.text.UnescapeTransliterator$2.<init>, com.ibm.icu.text.UnescapeTransliterator$3.<init>, com.ibm.icu.text.UnescapeTransliterator$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    UnescapeTransliterator(java.lang.String arg0, char[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // Доступ к полям: com.ibm.icu.text.UnescapeTransliterator.spec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 250
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.Replaceable.charAt, com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.lang.UCharacter.digit, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.UTF16.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.UnescapeTransliterator.spec, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 104
        // Числовые константы: 65535, 1114111
        // Вызовы методов: com.ibm.icu.text.UnescapeTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.Utility.appendNumber, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.text.UnescapeTransliterator.spec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
