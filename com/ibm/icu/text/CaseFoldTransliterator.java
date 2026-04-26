package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CaseFoldTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class CaseFoldTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    static final java.lang.String _ID = "Any-CaseFold";
    private final com.ibm.icu.impl.UCaseProps csp;
    private com.ibm.icu.text.ReplaceableContextIterator iter;
    private java.lang.StringBuilder result;
    static com.ibm.icu.text.SourceTargetUtility sourceTargetUtility;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 10
        // Строковые константы: "Any-CaseFold", "CaseFold", "Upper"
        // Вызовы методов: com.ibm.icu.text.CaseFoldTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory, com.ibm.icu.text.Transliterator.registerSpecialInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CaseFoldTransliterator() {
        // Байткод инструкций: 18
        // Строковые константы: "Any-CaseFold"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>, com.ibm.icu.text.ReplaceableContextIterator.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.text.CaseFoldTransliterator.csp, com.ibm.icu.text.CaseFoldTransliterator.iter, com.ibm.icu.text.CaseFoldTransliterator.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 113
        // Вызовы методов: com.ibm.icu.text.ReplaceableContextIterator.setText, java.lang.StringBuilder.setLength, com.ibm.icu.text.ReplaceableContextIterator.setIndex, com.ibm.icu.text.ReplaceableContextIterator.setLimit, com.ibm.icu.text.ReplaceableContextIterator.setContextLimits и другие...
        // Доступ к полям: com.ibm.icu.text.CaseFoldTransliterator.csp, com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.CaseFoldTransliterator.iter, com.ibm.icu.text.CaseFoldTransliterator.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.CaseFoldTransliterator$2.<init>, com.ibm.icu.text.SourceTargetUtility.<init>, com.ibm.icu.text.SourceTargetUtility.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.CaseFoldTransliterator.sourceTargetUtility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
