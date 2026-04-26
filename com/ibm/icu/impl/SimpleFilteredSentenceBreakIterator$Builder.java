package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/SimpleFilteredSentenceBreakIterator$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleFilteredSentenceBreakIterator$Builder extends com.ibm.icu.text.FilteredBreakIteratorBuilder {

    // ========== ПОЛЯ ==========
    private java.util.HashSet filterSet;
    static final int PARTIAL = 1;
    static final int MATCH = 2;
    static final int SuppressInReverse = 1;
    static final int AddToForward = 2;

    // ========== МЕТОДЫ ==========

    public SimpleFilteredSentenceBreakIterator$Builder(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleFilteredSentenceBreakIterator$Builder(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "exceptions/SentenceBreak"
        // Вызовы методов: com.ibm.icu.text.FilteredBreakIteratorBuilder.<init>, java.util.HashSet.<init>, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.findWithFallback, com.ibm.icu.impl.ICUResourceBundle.getSize
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.filterSet, com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleFilteredSentenceBreakIterator$Builder() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.FilteredBreakIteratorBuilder.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.filterSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean suppressBreakAfter(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashSet.add
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.filterSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean unsuppressBreakAfter(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashSet.remove
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.filterSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.BreakIterator wrapIteratorWithFilter(com.ibm.icu.text.BreakIterator arg0) {
        // Байткод инструкций: 223
        // Вызовы методов: java.util.HashSet.isEmpty, com.ibm.icu.util.CharsTrieBuilder.<init>, java.util.HashSet.size, java.util.HashSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator$Builder.filterSet, com.ibm.icu.util.StringTrieBuilder$Option.FAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
