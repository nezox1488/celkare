package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableTable$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableTable$Builder {

    // ========== ПОЛЯ ==========
    private final java.util.List cells;
    private java.util.Comparator rowComparator;
    private java.util.Comparator columnComparator;

    // ========== МЕТОДЫ ==========

    public ImmutableTable$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Lists.newArrayList
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.cells
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableTable$Builder orderRowsBy(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.rowComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableTable$Builder orderColumnsBy(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.columnComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableTable$Builder put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ImmutableTable.cellOf, java.util.List.add
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.cells
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableTable$Builder put(com.google.common.collect.Table$Cell arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.Table$Cell.getRowKey, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Table$Cell.getColumnKey, com.google.common.collect.Table$Cell.getValue, java.util.List.add
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.cells
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableTable$Builder putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Table.cellSet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableTable$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableTable$Builder combine(com.google.common.collect.ImmutableTable$Builder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.addAll
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.cells
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableTable build() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.size, com.google.common.collect.ImmutableTable.of, com.google.common.collect.Iterables.getOnlyElement, com.google.common.collect.SingletonImmutableTable.<init>, com.google.common.collect.RegularImmutableTable.forCells
        // Доступ к полям: com.google.common.collect.ImmutableTable$Builder.cells, com.google.common.collect.ImmutableTable$Builder.rowComparator, com.google.common.collect.ImmutableTable$Builder.columnComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
