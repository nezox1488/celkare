package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingIterator extends com.google.common.collect.ForwardingObject implements java.util.Iterator {

    // ========== МЕТОДЫ ==========

    protected ForwardingIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.Iterator delegate();

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingIterator.delegate, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingIterator.delegate, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingIterator.delegate, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
