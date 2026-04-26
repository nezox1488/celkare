package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractIndexedListIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractIndexedListIterator extends com.google.common.collect.UnmodifiableListIterator {

    // ========== ПОЛЯ ==========
    private final int size;
    private int position;

    // ========== МЕТОДЫ ==========

    protected abstract java.lang.Object get(int arg0);

    protected AbstractIndexedListIterator(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractIndexedListIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractIndexedListIterator(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.UnmodifiableListIterator.<init>, com.google.common.base.Preconditions.checkPositionIndex
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.size, com.google.common.collect.AbstractIndexedListIterator.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.position, com.google.common.collect.AbstractIndexedListIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object next() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractIndexedListIterator.hasNext, java.util.NoSuchElementException.<init>, com.google.common.collect.AbstractIndexedListIterator.get
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object previous() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractIndexedListIterator.hasPrevious, java.util.NoSuchElementException.<init>, com.google.common.collect.AbstractIndexedListIterator.get
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.AbstractIndexedListIterator.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
