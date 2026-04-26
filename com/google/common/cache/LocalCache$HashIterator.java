package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$HashIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class LocalCache$HashIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    int nextSegmentIndex;
    int nextTableIndex;
    com.google.common.cache.LocalCache$Segment currentSegment;
    java.util.concurrent.atomic.AtomicReferenceArray currentTable;
    com.google.common.cache.LocalCache$ReferenceEntry nextEntry;
    com.google.common.cache.LocalCache$WriteThroughEntry nextExternal;
    com.google.common.cache.LocalCache$WriteThroughEntry lastReturned;
    final com.google.common.cache.LocalCache this$0;

    // ========== МЕТОДЫ ==========

    LocalCache$HashIterator(com.google.common.cache.LocalCache arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.google.common.cache.LocalCache$HashIterator.advance
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.this$0, com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache$HashIterator.nextSegmentIndex, com.google.common.cache.LocalCache$HashIterator.nextTableIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object next();

    final void advance() {
        // Байткод инструкций: 51
        // Вызовы методов: com.google.common.cache.LocalCache$HashIterator.nextInChain, com.google.common.cache.LocalCache$HashIterator.nextInTable, java.util.concurrent.atomic.AtomicReferenceArray.length и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.nextExternal, com.google.common.cache.LocalCache$HashIterator.nextSegmentIndex, com.google.common.cache.LocalCache$HashIterator.this$0, com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache$HashIterator.currentSegment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean nextInChain() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNext, com.google.common.cache.LocalCache$HashIterator.advanceTo
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean nextInTable() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$HashIterator.advanceTo, com.google.common.cache.LocalCache$HashIterator.nextInChain
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.nextTableIndex, com.google.common.cache.LocalCache$HashIterator.currentTable, com.google.common.cache.LocalCache$HashIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean advanceTo(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache.getLiveValue, com.google.common.cache.LocalCache$WriteThroughEntry.<init>, com.google.common.cache.LocalCache$Segment.postReadCleanup и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.this$0, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$HashIterator.nextExternal, com.google.common.cache.LocalCache$HashIterator.currentSegment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.nextExternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.cache.LocalCache$WriteThroughEntry nextEntry() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.google.common.cache.LocalCache$HashIterator.advance
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.nextExternal, com.google.common.cache.LocalCache$HashIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.cache.LocalCache$WriteThroughEntry.getKey, com.google.common.cache.LocalCache.remove
        // Доступ к полям: com.google.common.cache.LocalCache$HashIterator.lastReturned, com.google.common.cache.LocalCache$HashIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
