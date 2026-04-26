package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingQueue extends com.google.common.collect.ForwardingCollection implements java.util.Queue {

    // ========== МЕТОДЫ ==========

    protected ForwardingQueue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.Queue delegate();

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate, java.util.Queue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate, java.util.Queue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate, java.util.Queue.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate, java.util.Queue.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object element() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate, java.util.Queue.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean standardOffer(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ForwardingQueue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object standardPeek() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ForwardingQueue.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardPoll() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ForwardingQueue.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
