package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Iterators$MergingIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Iterators$MergingIterator extends com.google.common.collect.UnmodifiableIterator {

    // ========== ПОЛЯ ==========
    final java.util.Queue queue;

    // ========== МЕТОДЫ ==========

    public Iterators$MergingIterator(java.lang.Iterable arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>, com.google.common.collect.Iterators$MergingIterator$1.<init>, java.util.PriorityQueue.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.Iterators$MergingIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Queue.isEmpty
        // Доступ к полям: com.google.common.collect.Iterators$MergingIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Queue.remove, com.google.common.collect.PeekingIterator.next, com.google.common.collect.PeekingIterator.hasNext, java.util.Queue.add
        // Доступ к полям: com.google.common.collect.Iterators$MergingIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
