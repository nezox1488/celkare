package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/AbstractIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private com.google.common.base.AbstractIterator$State state;
    private java.lang.Object next;

    // ========== МЕТОДЫ ==========

    protected AbstractIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.base.AbstractIterator$State.NOT_READY, com.google.common.base.AbstractIterator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object computeNext();

    protected final java.lang.Object endOfData() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.base.AbstractIterator$State.DONE, com.google.common.base.AbstractIterator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasNext() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.AbstractIterator$State.ordinal, com.google.common.base.AbstractIterator.tryToComputeNext
        // Доступ к полям: com.google.common.base.AbstractIterator.state, com.google.common.base.AbstractIterator$State.FAILED, com.google.common.base.AbstractIterator$1.$SwitchMap$com$google$common$base$AbstractIterator$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean tryToComputeNext() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.AbstractIterator.computeNext
        // Доступ к полям: com.google.common.base.AbstractIterator$State.FAILED, com.google.common.base.AbstractIterator.state, com.google.common.base.AbstractIterator.next, com.google.common.base.AbstractIterator$State.DONE, com.google.common.base.AbstractIterator$State.READY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object next() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.AbstractIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.google.common.base.AbstractIterator$State.NOT_READY, com.google.common.base.AbstractIterator.state, com.google.common.base.AbstractIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
