package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UppercaseTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class UppercaseTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    static final java.lang.String _ID = "Any-Upper";
    private final com.ibm.icu.util.ULocale locale;
    private final com.ibm.icu.impl.UCaseProps csp;
    private com.ibm.icu.text.ReplaceableContextIterator iter;
    private java.lang.StringBuilder result;
    private int caseLocale;
    com.ibm.icu.text.SourceTargetUtility sourceTargetUtility;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 6
        // Строковые константы: "Any-Upper"
        // Вызовы методов: com.ibm.icu.text.UppercaseTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UppercaseTransliterator(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Any-Upper"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>, com.ibm.icu.text.ReplaceableContextIterator.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // Доступ к полям: com.ibm.icu.text.UppercaseTransliterator.sourceTargetUtility, com.ibm.icu.text.UppercaseTransliterator.locale, com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.text.UppercaseTransliterator.csp, com.ibm.icu.text.UppercaseTransliterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 116
        // Вызовы методов: com.ibm.icu.text.ReplaceableContextIterator.setText, java.lang.StringBuilder.setLength, com.ibm.icu.text.ReplaceableContextIterator.setIndex, com.ibm.icu.text.ReplaceableContextIterator.setLimit, com.ibm.icu.text.ReplaceableContextIterator.setContextLimits и другие...
        // Доступ к полям: com.ibm.icu.text.UppercaseTransliterator.csp, com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.UppercaseTransliterator.iter, com.ibm.icu.text.UppercaseTransliterator.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.UppercaseTransliterator$2.<init>, com.ibm.icu.text.SourceTargetUtility.<init>, com.ibm.icu.text.SourceTargetUtility.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.UppercaseTransliterator.sourceTargetUtility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.util.ULocale access$000(com.ibm.icu.text.UppercaseTransliterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.UppercaseTransliterator.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
