package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/StandardTable$Row.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class StandardTable$Row extends com.google.common.collect.Maps$IteratorBasedAbstractMap {

    // ========== ПОЛЯ ==========
    final java.lang.Object rowKey;
    java.util.Map backingRowMap;
    final com.google.common.collect.StandardTable this$0;

    // ========== МЕТОДЫ ==========

    StandardTable$Row(com.google.common.collect.StandardTable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.StandardTable$Row.this$0, com.google.common.collect.StandardTable$Row.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Map backingRowMap() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.containsKey, com.google.common.collect.StandardTable$Row.computeBackingRowMap
        // Доступ к полям: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.StandardTable$Row.this$0, com.google.common.collect.StandardTable.backingMap, com.google.common.collect.StandardTable$Row.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map computeBackingRowMap() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.google.common.collect.StandardTable$Row.this$0, com.google.common.collect.StandardTable.backingMap, com.google.common.collect.StandardTable$Row.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void maintainEmptyInvariant() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, java.util.Map.isEmpty, java.util.Map.remove
        // Доступ к полям: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.StandardTable$Row.this$0, com.google.common.collect.StandardTable.backingMap, com.google.common.collect.StandardTable$Row.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.Maps.safeContainsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.Maps.safeGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.isEmpty, java.util.Map.put, com.google.common.collect.StandardTable.put
        // Доступ к полям: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.StandardTable$Row.this$0, com.google.common.collect.StandardTable$Row.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.Maps.safeRemove, com.google.common.collect.StandardTable$Row.maintainEmptyInvariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, java.util.Map.clear, com.google.common.collect.StandardTable$Row.maintainEmptyInvariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, java.util.Map.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, com.google.common.collect.Iterators.emptyModifiableIterator, java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.StandardTable$Row$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap, java.util.Spliterators.emptySpliterator, java.util.Map.entrySet, java.util.Set.spliterator, com.google.common.collect.CollectSpliterators.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map$Entry wrapEntry(java.util.Map$Entry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable$Row$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
