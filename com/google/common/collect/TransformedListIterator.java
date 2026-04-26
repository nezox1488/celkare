package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TransformedListIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class TransformedListIterator extends com.google.common.collect.TransformedIterator implements java.util.ListIterator {

    // ========== МЕТОДЫ ==========

    TransformedListIterator(java.util.ListIterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TransformedIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.ListIterator backingIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Iterators.cast
        // Доступ к полям: com.google.common.collect.TransformedListIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasPrevious() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TransformedListIterator.backingIterator, java.util.ListIterator.hasPrevious
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object previous() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TransformedListIterator.backingIterator, java.util.ListIterator.previous, com.google.common.collect.TransformedListIterator.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int nextIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TransformedListIterator.backingIterator, java.util.ListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int previousIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TransformedListIterator.backingIterator, java.util.ListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
