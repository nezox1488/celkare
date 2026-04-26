package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/StandardTable$CellIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class StandardTable$CellIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.util.Iterator rowIterator;
    java.util.Map$Entry rowEntry;
    java.util.Iterator columnIterator;
    final com.google.common.collect.StandardTable this$0;

    // ========== МЕТОДЫ ==========

    private StandardTable$CellIterator(com.google.common.collect.StandardTable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.Iterators.emptyModifiableIterator
        // Доступ к полям: com.google.common.collect.StandardTable$CellIterator.this$0, com.google.common.collect.StandardTable.backingMap, com.google.common.collect.StandardTable$CellIterator.rowIterator, com.google.common.collect.StandardTable$CellIterator.columnIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.StandardTable$CellIterator.rowIterator, com.google.common.collect.StandardTable$CellIterator.columnIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Table$Cell next() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue, java.util.Map.entrySet, java.util.Set.iterator
        // Доступ к полям: com.google.common.collect.StandardTable$CellIterator.columnIterator, com.google.common.collect.StandardTable$CellIterator.rowIterator, com.google.common.collect.StandardTable$CellIterator.rowEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Iterator.remove, java.util.Map$Entry.getValue, java.util.Map.isEmpty
        // Доступ к полям: com.google.common.collect.StandardTable$CellIterator.columnIterator, com.google.common.collect.StandardTable$CellIterator.rowEntry, com.google.common.collect.StandardTable$CellIterator.rowIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardTable$CellIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    StandardTable$CellIterator(com.google.common.collect.StandardTable arg0, com.google.common.collect.StandardTable$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardTable$CellIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
