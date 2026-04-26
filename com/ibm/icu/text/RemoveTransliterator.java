package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RemoveTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RemoveTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    private static final java.lang.String _ID = "Any-Remove";

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 10
        // Строковые константы: "Any-Remove", "Remove", "Null"
        // Вызовы методов: com.ibm.icu.text.RemoveTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory, com.ibm.icu.text.Transliterator.registerSpecialInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RemoveTransliterator() {
        // Байткод инструкций: 5
        // Строковые константы: "Any-Remove"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 26
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.Replaceable.replace
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.RemoveTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
