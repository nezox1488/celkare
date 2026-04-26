package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingListIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingListIterator extends com.google.common.collect.ForwardingIterator implements java.util.ListIterator {

    // ========== МЕТОДЫ ==========

    protected ForwardingListIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.ListIterator delegate();

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate, java.util.ListIterator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate, java.util.ListIterator.hasPrevious
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate, java.util.ListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate, java.util.ListIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int previousIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate, java.util.ListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate, java.util.ListIterator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Iterator delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingListIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
