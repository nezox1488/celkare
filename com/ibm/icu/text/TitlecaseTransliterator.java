package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TitlecaseTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TitlecaseTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    static final java.lang.String _ID = "Any-Title";
    private final com.ibm.icu.util.ULocale locale;
    private final com.ibm.icu.impl.UCaseProps csp;
    private com.ibm.icu.text.ReplaceableContextIterator iter;
    private java.lang.StringBuilder result;
    private int caseLocale;
    com.ibm.icu.text.SourceTargetUtility sourceTargetUtility;

    // ========== МЕТОДЫ ==========

    static void register() {
        // Байткод инструкций: 10
        // Строковые константы: "Any-Title", "Title", "Lower"
        // Вызовы методов: com.ibm.icu.text.TitlecaseTransliterator$1.<init>, com.ibm.icu.text.Transliterator.registerFactory, com.ibm.icu.text.TitlecaseTransliterator.registerSpecialInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TitlecaseTransliterator(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Any-Title"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>, com.ibm.icu.text.TitlecaseTransliterator.setMaximumContextLength, com.ibm.icu.text.ReplaceableContextIterator.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // Доступ к полям: com.ibm.icu.text.TitlecaseTransliterator.sourceTargetUtility, com.ibm.icu.text.TitlecaseTransliterator.locale, com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.text.TitlecaseTransliterator.csp, com.ibm.icu.text.TitlecaseTransliterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 180
        // Вызовы методов: com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.impl.UCaseProps.getTypeOrIgnorable, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.ReplaceableContextIterator.setText, com.ibm.icu.text.ReplaceableContextIterator.setIndex и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.contextStart, com.ibm.icu.text.TitlecaseTransliterator.csp, com.ibm.icu.text.TitlecaseTransliterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.TitlecaseTransliterator$2.<init>, com.ibm.icu.text.SourceTargetUtility.<init>, com.ibm.icu.text.SourceTargetUtility.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.TitlecaseTransliterator.sourceTargetUtility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.util.ULocale access$000(com.ibm.icu.text.TitlecaseTransliterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TitlecaseTransliterator.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
