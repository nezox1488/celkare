package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/DenseImmutableTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DenseImmutableTable extends com.google.common.collect.RegularImmutableTable {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.ImmutableMap rowKeyToIndex;
    private final com.google.common.collect.ImmutableMap columnKeyToIndex;
    private final com.google.common.collect.ImmutableMap rowMap;
    private final com.google.common.collect.ImmutableMap columnMap;
    private final int[] rowCounts;
    private final int[] columnCounts;
    private final java.lang.Object[][] values;
    private final int[] cellRowIndices;
    private final int[] cellColumnIndices;

    // ========== МЕТОДЫ ==========

    DenseImmutableTable(com.google.common.collect.ImmutableList arg0, com.google.common.collect.ImmutableSet arg1, com.google.common.collect.ImmutableSet arg2) {
        // Байткод инструкций: 146
        // Строковые константы: "duplicate key: (%s, %s)"
        // Вызовы методов: com.google.common.collect.RegularImmutableTable.<init>, com.google.common.collect.ImmutableSet.size, com.google.common.collect.Maps.indexMap, com.google.common.collect.ImmutableMap.size, com.google.common.collect.ImmutableList.size и другие...
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.values, com.google.common.collect.DenseImmutableTable.rowKeyToIndex, com.google.common.collect.DenseImmutableTable.columnKeyToIndex, com.google.common.collect.DenseImmutableTable.rowCounts, com.google.common.collect.DenseImmutableTable.columnCounts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableMap columnMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap rowMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, java.lang.Integer.intValue
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.rowKeyToIndex, com.google.common.collect.DenseImmutableTable.columnKeyToIndex, com.google.common.collect.DenseImmutableTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.cellRowIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.Table$Cell getCell(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.DenseImmutableTable.rowKeySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableList.get, com.google.common.collect.DenseImmutableTable.columnKeySet, com.google.common.collect.DenseImmutableTable.cellOf
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.cellRowIndices, com.google.common.collect.DenseImmutableTable.cellColumnIndices, com.google.common.collect.DenseImmutableTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getValue(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.values, com.google.common.collect.DenseImmutableTable.cellRowIndices, com.google.common.collect.DenseImmutableTable.cellColumnIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableTable$SerializedForm createSerializedForm() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableTable$SerializedForm.create
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.cellRowIndices, com.google.common.collect.DenseImmutableTable.cellColumnIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DenseImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DenseImmutableTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$200(com.google.common.collect.DenseImmutableTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.rowCounts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMap access$300(com.google.common.collect.DenseImmutableTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[][] access$400(com.google.common.collect.DenseImmutableTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$500(com.google.common.collect.DenseImmutableTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.columnCounts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMap access$600(com.google.common.collect.DenseImmutableTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable.rowKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
