package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Tables$TransformedTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Tables$TransformedTable extends com.google.common.collect.AbstractTable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Table fromTable;
    final com.google.common.base.Function function;

    // ========== МЕТОДЫ ==========

    Tables$TransformedTable(com.google.common.collect.Table arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractTable.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable, com.google.common.collect.Tables$TransformedTable.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Table.contains
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Tables$TransformedTable.contains, com.google.common.collect.Table.get, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.function, com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Table.size
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Table.clear
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Tables$TransformedTable.contains, com.google.common.collect.Table.remove, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.function, com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map row(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Table.row, com.google.common.collect.Maps.transformValues
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable, com.google.common.collect.Tables$TransformedTable.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Table.column, com.google.common.collect.Maps.transformValues
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable, com.google.common.collect.Tables$TransformedTable.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Function cellFunction() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Tables$TransformedTable$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator cellIterator() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Table.cellSet, java.util.Set.iterator, com.google.common.collect.Tables$TransformedTable.cellFunction, com.google.common.collect.Iterators.transform
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator cellSpliterator() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Table.cellSet, java.util.Set.spliterator, com.google.common.collect.Tables$TransformedTable.cellFunction, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Table.rowKeySet
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Table.columnKeySet
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Table.values, com.google.common.collect.Collections2.transform
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable, com.google.common.collect.Tables$TransformedTable.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Tables$TransformedTable$2.<init>, com.google.common.collect.Table.rowMap, com.google.common.collect.Maps.transformValues
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Tables$TransformedTable$3.<init>, com.google.common.collect.Table.columnMap, com.google.common.collect.Maps.transformValues
        // Доступ к полям: com.google.common.collect.Tables$TransformedTable.fromTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
