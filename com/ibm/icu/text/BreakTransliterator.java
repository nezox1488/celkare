package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BreakTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class BreakTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.BreakIterator field76;
    private java.lang.String insertion;
    private int[] boundaries;
    private int boundaryCount;
    static final int LETTER_OR_MARK_MASK = 510;

    // ========== МЕТОДЫ ==========

    public BreakTransliterator(java.lang.String arg0, com.ibm.icu.text.UnicodeFilter arg1, com.ibm.icu.text.BreakIterator arg2, java.lang.String arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.boundaries, com.ibm.icu.text.BreakTransliterator.boundaryCount, com.ibm.icu.text.BreakTransliterator.bi, com.ibm.icu.text.BreakTransliterator.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BreakTransliterator(java.lang.String arg0, com.ibm.icu.text.UnicodeFilter arg1) {
        // Байткод инструкций: 7
        // Строковые константы: " "
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getInsertion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInsertion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.BreakIterator getBreakIterator() {
        // Байткод инструкций: 14
        // Строковые константы: "th_TH"
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, com.ibm.icu.text.BreakIterator.getWordInstance
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.bi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBreakIterator(com.ibm.icu.text.BreakIterator arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.bi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 183
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator.getBreakIterator, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.<init>, com.ibm.icu.text.BreakIterator.setText, com.ibm.icu.text.BreakIterator.first, com.ibm.icu.text.UTF16.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.boundaryCount, com.ibm.icu.text.BreakTransliterator.bi, com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.BreakTransliterator.boundaries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void register() {
        // Байткод инструкций: 10
        // Строковые константы: "Any-BreakInternal"
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator.<init>, com.ibm.icu.text.Transliterator.registerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.size, com.ibm.icu.text.UnicodeSet.addAll
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
