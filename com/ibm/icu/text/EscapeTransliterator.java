package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/EscapeTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class EscapeTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    private java.lang.String prefix;
    private java.lang.String suffix;
    private int radix;
    private int minDigits;
    private boolean grokSupplementals;
    private com.ibm.icu.text.EscapeTransliterator supplementalHandler;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 41
        // Строковые константы: "Any-Hex/Unicode", "Any-Hex/Java", "Any-Hex/C" и еще 5
        // Вызовы методов: com.ibm.icu.text.EscapeTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory, com.ibm.icu.text.EscapeTransliterator$2.<init>, com.ibm.icu.text.EscapeTransliterator$3.<init>, com.ibm.icu.text.EscapeTransliterator$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EscapeTransliterator(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3, int arg4, boolean arg5, com.ibm.icu.text.EscapeTransliterator arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // Доступ к полям: com.ibm.icu.text.EscapeTransliterator.prefix, com.ibm.icu.text.EscapeTransliterator.suffix, com.ibm.icu.text.EscapeTransliterator.radix, com.ibm.icu.text.EscapeTransliterator.minDigits, com.ibm.icu.text.EscapeTransliterator.grokSupplementals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 151
        // Числовые константы: -65536
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.Replaceable.charAt, com.ibm.icu.text.UTF16.getCharCount и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.EscapeTransliterator.prefix, com.ibm.icu.text.EscapeTransliterator.grokSupplementals, com.ibm.icu.text.EscapeTransliterator.supplementalHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: com.ibm.icu.text.EscapeTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.size, java.lang.StringBuilder.<init>, com.ibm.icu.impl.Utility.appendNumber и другие...
        // Доступ к полям: com.ibm.icu.text.EscapeTransliterator.prefix, com.ibm.icu.text.EscapeTransliterator.suffix, com.ibm.icu.text.EscapeTransliterator.radix, com.ibm.icu.text.EscapeTransliterator.minDigits, com.ibm.icu.text.EscapeTransliterator.supplementalHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
