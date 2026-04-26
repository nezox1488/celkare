package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NameUnicodeTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class NameUnicodeTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    static final java.lang.String _ID = "Name-Any";
    static final java.lang.String OPEN_PAT = "\N~{~";
    static final char OPEN_DELIM = 92;
    static final char CLOSE_DELIM = 125;
    static final char SPACE = 32;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 6
        // Строковые константы: "Name-Any"
        // Вызовы методов: com.ibm.icu.text.NameUnicodeTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NameUnicodeTransliterator(com.ibm.icu.text.UnicodeFilter arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Name-Any"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 200
        // Строковые константы: "\N~{~"
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getMaxCharNameLength, java.lang.StringBuffer.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.impl.UCharacterName.getCharNameCharacters, com.ibm.icu.text.Replaceable.char32At и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterName.INSTANCE, com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "\N{", "\N{"
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.NameUnicodeTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.containsAll, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
