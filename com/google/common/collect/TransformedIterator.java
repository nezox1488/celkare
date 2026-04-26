package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TransformedIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class TransformedIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.util.Iterator backingIterator;

    // ========== МЕТОДЫ ==========

    TransformedIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.TransformedIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object transform(java.lang.Object arg0);

    public final boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.TransformedIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object next() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Iterator.next, com.google.common.collect.TransformedIterator.transform
        // Доступ к полям: com.google.common.collect.TransformedIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Iterator.remove
        // Доступ к полям: com.google.common.collect.TransformedIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
