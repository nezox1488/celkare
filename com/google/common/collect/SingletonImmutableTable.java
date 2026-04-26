package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/SingletonImmutableTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class SingletonImmutableTable extends com.google.common.collect.ImmutableTable {

    // ========== ПОЛЯ ==========
    final java.lang.Object singleRowKey;
    final java.lang.Object singleColumnKey;
    final java.lang.Object singleValue;

    // ========== МЕТОДЫ ==========

    SingletonImmutableTable(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableTable.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.SingletonImmutableTable.singleRowKey, com.google.common.collect.SingletonImmutableTable.singleColumnKey, com.google.common.collect.SingletonImmutableTable.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SingletonImmutableTable(com.google.common.collect.Table$Cell arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Table$Cell.getRowKey, com.google.common.collect.Table$Cell.getColumnKey, com.google.common.collect.Table$Cell.getValue, com.google.common.collect.SingletonImmutableTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableMap column(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.SingletonImmutableTable.containsColumn, com.google.common.collect.ImmutableMap.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableTable.singleRowKey, com.google.common.collect.SingletonImmutableTable.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap columnMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableMap.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableTable.singleColumnKey, com.google.common.collect.SingletonImmutableTable.singleRowKey, com.google.common.collect.SingletonImmutableTable.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap rowMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableMap.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableTable.singleRowKey, com.google.common.collect.SingletonImmutableTable.singleColumnKey, com.google.common.collect.SingletonImmutableTable.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.ImmutableSet createCellSet() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.cellOf, com.google.common.collect.ImmutableSet.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableTable.singleRowKey, com.google.common.collect.SingletonImmutableTable.singleColumnKey, com.google.common.collect.SingletonImmutableTable.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableCollection createValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSet.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableTable.singleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableTable$SerializedForm createSerializedForm() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableTable$SerializedForm.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.createValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createCellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.createCellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
