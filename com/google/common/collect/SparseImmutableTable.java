package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/SparseImmutableTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SparseImmutableTable extends com.google.common.collect.RegularImmutableTable {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.ImmutableTable EMPTY;
    private final com.google.common.collect.ImmutableMap rowMap;
    private final com.google.common.collect.ImmutableMap columnMap;
    private final int[] cellRowIndices;
    private final int[] cellColumnInRowIndices;

    // ========== МЕТОДЫ ==========

    SparseImmutableTable(com.google.common.collect.ImmutableList arg0, com.google.common.collect.ImmutableSet arg1, com.google.common.collect.ImmutableSet arg2) {
        // Байткод инструкций: 210
        // Строковые константы: "Duplicate value for row=", ", column=", ": " и еще 1
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.<init>, com.google.common.collect.Maps.indexMap, com.google.common.collect.Maps.newLinkedHashMap, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.cellRowIndices, com.google.common.collect.SparseImmutableTable.cellColumnInRowIndices, com.google.common.collect.SparseImmutableTable.rowMap, com.google.common.collect.SparseImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableMap columnMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap rowMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.cellRowIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.Table$Cell getCell(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.collect.ImmutableMap.entrySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableList.get, java.util.Map$Entry.getValue, java.util.Map$Entry.getKey
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.cellRowIndices, com.google.common.collect.SparseImmutableTable.rowMap, com.google.common.collect.SparseImmutableTable.cellColumnInRowIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getValue(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ImmutableMap.values, com.google.common.collect.ImmutableCollection.asList, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.cellRowIndices, com.google.common.collect.SparseImmutableTable.rowMap, com.google.common.collect.SparseImmutableTable.cellColumnInRowIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableTable$SerializedForm createSerializedForm() {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.collect.SparseImmutableTable.columnKeySet, com.google.common.collect.Maps.indexMap, com.google.common.collect.SparseImmutableTable.cellSet, com.google.common.collect.ImmutableSet.size, com.google.common.collect.ImmutableSet.iterator
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.cellRowIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SparseImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SparseImmutableTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
