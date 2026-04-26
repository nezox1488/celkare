package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class RegularImmutableTable extends com.google.common.collect.ImmutableTable {

    // ========== МЕТОДЫ ==========

    RegularImmutableTable() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.Table$Cell getCell(int arg0);

    final com.google.common.collect.ImmutableSet createCellSet() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.isEmpty, com.google.common.collect.ImmutableSet.of, com.google.common.collect.RegularImmutableTable$CellSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.Object getValue(int arg0);

    final com.google.common.collect.ImmutableCollection createValues() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.isEmpty, com.google.common.collect.ImmutableList.of, com.google.common.collect.RegularImmutableTable$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableTable forCells(java.util.List arg0, java.util.Comparator arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableTable$1.<init>, java.util.Collections.sort, com.google.common.collect.RegularImmutableTable.forCellsInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableTable forCells(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.forCellsInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.google.common.collect.RegularImmutableTable forCellsInternal(java.lang.Iterable arg0, java.util.Comparator arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.LinkedHashSet.<init>, com.google.common.collect.ImmutableList.copyOf, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableTable forOrderedComponents(com.google.common.collect.ImmutableList arg0, com.google.common.collect.ImmutableSet arg1, com.google.common.collect.ImmutableSet arg2) {
        // Байткод инструкций: 30
        // Числовые константы: 2
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableSet.size, com.google.common.collect.DenseImmutableTable.<init>, com.google.common.collect.SparseImmutableTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.createValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createCellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.createCellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
