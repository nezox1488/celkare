package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$IteratorBasedAbstractMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Maps$IteratorBasedAbstractMap extends java.util.AbstractMap {

    // ========== МЕТОДЫ ==========

    Maps$IteratorBasedAbstractMap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.AbstractMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int size();

    abstract java.util.Iterator entryIterator();

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.entryIterator, com.google.common.collect.Maps$IteratorBasedAbstractMap.size, java.util.Spliterators.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void forEachEntry(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.entryIterator, java.util.Iterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.entryIterator, com.google.common.collect.Iterators.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
