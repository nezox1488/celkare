package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableTable$CollectorState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ImmutableTable$CollectorState {

    // ========== ПОЛЯ ==========
    final java.util.List insertionOrder;
    final com.google.common.collect.Table table;

    // ========== МЕТОДЫ ==========

    private ImmutableTable$CollectorState() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.google.common.collect.HashBasedTable.create
        // Доступ к полям: com.google.common.collect.ImmutableTable$CollectorState.insertionOrder, com.google.common.collect.ImmutableTable$CollectorState.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.util.function.BinaryOperator arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.Table.get, com.google.common.collect.ImmutableTable$MutableCell.<init>, java.util.List.add, com.google.common.collect.Table.put, com.google.common.collect.ImmutableTable$MutableCell.merge
        // Доступ к полям: com.google.common.collect.ImmutableTable$CollectorState.table, com.google.common.collect.ImmutableTable$CollectorState.insertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.ImmutableTable$CollectorState combine(com.google.common.collect.ImmutableTable$CollectorState arg0, java.util.function.BinaryOperator arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableTable$MutableCell.getRowKey, com.google.common.collect.ImmutableTable$MutableCell.getColumnKey
        // Доступ к полям: com.google.common.collect.ImmutableTable$CollectorState.insertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableTable toTable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable.access$000
        // Доступ к полям: com.google.common.collect.ImmutableTable$CollectorState.insertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableTable$CollectorState(com.google.common.collect.ImmutableTable$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable$CollectorState.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
