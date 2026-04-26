package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MultitransformedIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class MultitransformedIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.util.Iterator backingIterator;
    private java.util.Iterator current;
    private java.util.Iterator removeFrom;

    // ========== МЕТОДЫ ==========

    MultitransformedIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Iterators.emptyIterator, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.MultitransformedIterator.current, com.google.common.collect.MultitransformedIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.util.Iterator transform(java.lang.Object arg0);

    public boolean hasNext() {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.MultitransformedIterator.transform
        // Доступ к полям: com.google.common.collect.MultitransformedIterator.current, com.google.common.collect.MultitransformedIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MultitransformedIterator.hasNext, java.util.NoSuchElementException.<init>, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.MultitransformedIterator.current, com.google.common.collect.MultitransformedIterator.removeFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, java.util.Iterator.remove
        // Доступ к полям: com.google.common.collect.MultitransformedIterator.removeFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
