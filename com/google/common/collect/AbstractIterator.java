package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractIterator extends com.google.common.collect.UnmodifiableIterator {

    // ========== ПОЛЯ ==========
    private com.google.common.collect.AbstractIterator$State state;
    private java.lang.Object next;

    // ========== МЕТОДЫ ==========

    protected AbstractIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>
        // Доступ к полям: com.google.common.collect.AbstractIterator$State.NOT_READY, com.google.common.collect.AbstractIterator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object computeNext();

    protected final java.lang.Object endOfData() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.AbstractIterator$State.DONE, com.google.common.collect.AbstractIterator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean hasNext() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.collect.AbstractIterator$State.ordinal, com.google.common.collect.AbstractIterator.tryToComputeNext
        // Доступ к полям: com.google.common.collect.AbstractIterator.state, com.google.common.collect.AbstractIterator$State.FAILED, com.google.common.collect.AbstractIterator$1.$SwitchMap$com$google$common$collect$AbstractIterator$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean tryToComputeNext() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.AbstractIterator.computeNext
        // Доступ к полям: com.google.common.collect.AbstractIterator$State.FAILED, com.google.common.collect.AbstractIterator.state, com.google.common.collect.AbstractIterator.next, com.google.common.collect.AbstractIterator$State.DONE, com.google.common.collect.AbstractIterator$State.READY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object next() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.AbstractIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.google.common.collect.AbstractIterator$State.NOT_READY, com.google.common.collect.AbstractIterator.state, com.google.common.collect.AbstractIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object peek() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.AbstractIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.google.common.collect.AbstractIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
