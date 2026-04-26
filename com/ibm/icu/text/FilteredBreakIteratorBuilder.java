package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/FilteredBreakIteratorBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class FilteredBreakIteratorBuilder {

    // ========== МЕТОДЫ ==========

    public static final com.ibm.icu.text.FilteredBreakIteratorBuilder getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.FilteredBreakIteratorBuilder getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.FilteredBreakIteratorBuilder getEmptyInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean suppressBreakAfter(java.lang.CharSequence arg0);

    public abstract boolean unsuppressBreakAfter(java.lang.CharSequence arg0);

    public abstract com.ibm.icu.text.BreakIterator wrapIteratorWithFilter(com.ibm.icu.text.BreakIterator arg0);

    protected FilteredBreakIteratorBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
