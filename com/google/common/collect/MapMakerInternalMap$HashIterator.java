package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$HashIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class MapMakerInternalMap$HashIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    int nextSegmentIndex;
    int nextTableIndex;
    com.google.common.collect.MapMakerInternalMap$Segment currentSegment;
    java.util.concurrent.atomic.AtomicReferenceArray currentTable;
    com.google.common.collect.MapMakerInternalMap$InternalEntry nextEntry;
    com.google.common.collect.MapMakerInternalMap$WriteThroughEntry nextExternal;
    com.google.common.collect.MapMakerInternalMap$WriteThroughEntry lastReturned;
    final com.google.common.collect.MapMakerInternalMap this$0;

    // ========== МЕТОДЫ ==========

    MapMakerInternalMap$HashIterator(com.google.common.collect.MapMakerInternalMap arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.MapMakerInternalMap$HashIterator.advance
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.this$0, com.google.common.collect.MapMakerInternalMap.segments, com.google.common.collect.MapMakerInternalMap$HashIterator.nextSegmentIndex, com.google.common.collect.MapMakerInternalMap$HashIterator.nextTableIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object next();

    final void advance() {
        // Байткод инструкций: 51
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$HashIterator.nextInChain, com.google.common.collect.MapMakerInternalMap$HashIterator.nextInTable, java.util.concurrent.atomic.AtomicReferenceArray.length и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.nextExternal, com.google.common.collect.MapMakerInternalMap$HashIterator.nextSegmentIndex, com.google.common.collect.MapMakerInternalMap$HashIterator.this$0, com.google.common.collect.MapMakerInternalMap.segments, com.google.common.collect.MapMakerInternalMap$HashIterator.currentSegment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean nextInChain() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getNext, com.google.common.collect.MapMakerInternalMap$HashIterator.advanceTo
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean nextInTable() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$HashIterator.advanceTo, com.google.common.collect.MapMakerInternalMap$HashIterator.nextInChain
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.nextTableIndex, com.google.common.collect.MapMakerInternalMap$HashIterator.currentTable, com.google.common.collect.MapMakerInternalMap$HashIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean advanceTo(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap.getLiveValue, com.google.common.collect.MapMakerInternalMap$WriteThroughEntry.<init>, com.google.common.collect.MapMakerInternalMap$Segment.postReadCleanup
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.this$0, com.google.common.collect.MapMakerInternalMap$HashIterator.nextExternal, com.google.common.collect.MapMakerInternalMap$HashIterator.currentSegment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.nextExternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.MapMakerInternalMap$WriteThroughEntry nextEntry() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.google.common.collect.MapMakerInternalMap$HashIterator.advance
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.nextExternal, com.google.common.collect.MapMakerInternalMap$HashIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.MapMakerInternalMap$WriteThroughEntry.getKey, com.google.common.collect.MapMakerInternalMap.remove
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$HashIterator.lastReturned, com.google.common.collect.MapMakerInternalMap$HashIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
