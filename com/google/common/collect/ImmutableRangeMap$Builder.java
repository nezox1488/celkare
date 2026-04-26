package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableRangeMap$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableRangeMap$Builder {

    // ========== ПОЛЯ ==========
    private final java.util.List entries;

    // ========== МЕТОДЫ ==========

    public ImmutableRangeMap$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Lists.newArrayList
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap$Builder.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableRangeMap$Builder put(com.google.common.collect.Range arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Range must not be empty, but w..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Range.isEmpty, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Maps.immutableEntry, java.util.List.add
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap$Builder.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeMap$Builder putAll(com.google.common.collect.RangeMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.RangeMap.asMapOfRanges, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeMap build() {
        // Байткод инструкций: 97
        // Строковые константы: "Overlapping ranges: range ", " overlaps with entry "
        // Вызовы методов: com.google.common.collect.Ordering.onKeys, java.util.Collections.sort, java.util.List.size, com.google.common.collect.ImmutableList$Builder.<init>, java.util.List.get и другие...
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap$Builder.entries, com.google.common.collect.Range.RANGE_LEX_ORDERING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
