package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Iterators$PeekingImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Iterators$PeekingImpl implements com.google.common.collect.PeekingIterator {

    // ========== ПОЛЯ ==========
    private final java.util.Iterator iterator;
    private boolean hasPeeked;
    private java.lang.Object peekedElement;

    // ========== МЕТОДЫ ==========

    public Iterators$PeekingImpl(java.util.Iterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Iterators$PeekingImpl.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.Iterators$PeekingImpl.hasPeeked, com.google.common.collect.Iterators$PeekingImpl.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.Iterators$PeekingImpl.hasPeeked, com.google.common.collect.Iterators$PeekingImpl.iterator, com.google.common.collect.Iterators$PeekingImpl.peekedElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 14
        // Строковые константы: "Can't remove after you've peek..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.util.Iterator.remove
        // Доступ к полям: com.google.common.collect.Iterators$PeekingImpl.hasPeeked, com.google.common.collect.Iterators$PeekingImpl.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.Iterators$PeekingImpl.hasPeeked, com.google.common.collect.Iterators$PeekingImpl.iterator, com.google.common.collect.Iterators$PeekingImpl.peekedElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
