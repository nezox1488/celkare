package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NormalizationTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class NormalizationTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.text.Normalizer2 norm2;
    static final java.util.Map SOURCE_CACHE;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 47
        // Строковые константы: "Any-NFC", "Any-NFD", "Any-NFKC" и еще 11
        // Вызовы методов: com.ibm.icu.text.NormalizationTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory, com.ibm.icu.text.NormalizationTransliterator$2.<init>, com.ibm.icu.text.NormalizationTransliterator$3.<init>, com.ibm.icu.text.NormalizationTransliterator$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private NormalizationTransliterator(java.lang.String arg0, com.ibm.icu.text.Normalizer2 arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // Доступ к полям: com.ibm.icu.text.NormalizationTransliterator.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.Replaceable.char32At, java.lang.StringBuilder.setLength, java.lang.StringBuilder.appendCodePoint, java.lang.Character.charCount и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.NormalizationTransliterator.norm2, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Map.get, com.ibm.icu.text.NormalizationTransliterator$NormalizingTransform.<init>, com.ibm.icu.text.SourceTargetUtility.<init>, java.util.Map.put, com.ibm.icu.text.SourceTargetUtility.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.NormalizationTransliterator.SOURCE_CACHE, com.ibm.icu.text.NormalizationTransliterator.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    NormalizationTransliterator(java.lang.String arg0, com.ibm.icu.text.Normalizer2 arg1, com.ibm.icu.text.NormalizationTransliterator$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.NormalizationTransliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
