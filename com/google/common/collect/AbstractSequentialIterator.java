package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractSequentialIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSequentialIterator extends com.google.common.collect.UnmodifiableIterator {

    // ========== ПОЛЯ ==========
    private java.lang.Object nextOrNull;

    // ========== МЕТОДЫ ==========

    protected AbstractSequentialIterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>
        // Доступ к полям: com.google.common.collect.AbstractSequentialIterator.nextOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object computeNext(java.lang.Object arg0);

    public final boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.AbstractSequentialIterator.nextOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object next() {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.AbstractSequentialIterator.hasNext, java.util.NoSuchElementException.<init>, com.google.common.collect.AbstractSequentialIterator.computeNext
        // Доступ к полям: com.google.common.collect.AbstractSequentialIterator.nextOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
