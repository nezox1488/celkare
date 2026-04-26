package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableRangeSet$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ImmutableRangeSet$Builder {

    // ========== ПОЛЯ ==========
    private final java.util.List ranges;

    // ========== МЕТОДЫ ==========

    public ImmutableRangeSet$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Lists.newArrayList
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet$Builder.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableRangeSet$Builder add(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "range must not be empty, but w..."
        // Вызовы методов: com.google.common.collect.Range.isEmpty, com.google.common.base.Preconditions.checkArgument, java.util.List.add
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet$Builder.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet$Builder addAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RangeSet.asRanges, com.google.common.collect.ImmutableRangeSet$Builder.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet$Builder addAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableRangeSet$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet build() {
        // Байткод инструкций: 85
        // Строковые константы: "Overlapping ranges not permitt..."
        // Вызовы методов: java.util.List.size, com.google.common.collect.ImmutableList$Builder.<init>, java.util.Collections.sort, java.util.List.iterator, com.google.common.collect.Iterators.peekingIterator и другие...
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet$Builder.ranges, com.google.common.collect.Range.RANGE_LEX_ORDERING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
