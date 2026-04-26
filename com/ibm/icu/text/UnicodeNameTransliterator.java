package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeNameTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class UnicodeNameTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    static final java.lang.String _ID = "Any-Name";
    static final java.lang.String OPEN_DELIM = "\N{";
    static final char CLOSE_DELIM = 125;
    static final int OPEN_DELIM_LEN = 3;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 6
        // Строковые константы: "Any-Name"
        // Вызовы методов: com.ibm.icu.text.UnicodeNameTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeNameTransliterator(com.ibm.icu.text.UnicodeFilter arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Any-Name"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 82
        // Строковые константы: "\N{"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.lang.UCharacter.getExtendedName, java.lang.StringBuilder.setLength и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 40
        // Строковые константы: "\N{"
        // Вызовы методов: com.ibm.icu.text.UnicodeNameTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.size, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
