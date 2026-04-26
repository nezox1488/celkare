package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Splitter$SplittingIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Splitter$SplittingIterator extends com.google.common.base.AbstractIterator {

    // ========== ПОЛЯ ==========
    final java.lang.CharSequence toSplit;
    final com.google.common.base.CharMatcher trimmer;
    final boolean omitEmptyStrings;
    int offset;
    int limit;

    // ========== МЕТОДЫ ==========

    abstract int separatorStart(int arg0);

    abstract int separatorEnd(int arg0);

    protected Splitter$SplittingIterator(com.google.common.base.Splitter arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.AbstractIterator.<init>, com.google.common.base.Splitter.access$200, com.google.common.base.Splitter.access$300, com.google.common.base.Splitter.access$400
        // Доступ к полям: com.google.common.base.Splitter$SplittingIterator.offset, com.google.common.base.Splitter$SplittingIterator.trimmer, com.google.common.base.Splitter$SplittingIterator.omitEmptyStrings, com.google.common.base.Splitter$SplittingIterator.limit, com.google.common.base.Splitter$SplittingIterator.toSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String computeNext() {
        // Байткод инструкций: 144
        // Вызовы методов: com.google.common.base.Splitter$SplittingIterator.separatorStart, java.lang.CharSequence.length, com.google.common.base.Splitter$SplittingIterator.separatorEnd, java.lang.CharSequence.charAt, com.google.common.base.CharMatcher.matches и другие...
        // Доступ к полям: com.google.common.base.Splitter$SplittingIterator.offset, com.google.common.base.Splitter$SplittingIterator.toSplit, com.google.common.base.Splitter$SplittingIterator.trimmer, com.google.common.base.Splitter$SplittingIterator.omitEmptyStrings, com.google.common.base.Splitter$SplittingIterator.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object computeNext() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Splitter$SplittingIterator.computeNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
