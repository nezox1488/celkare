package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ForwardingBlockingDeque.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingBlockingDeque extends com.google.common.collect.ForwardingDeque implements java.util.concurrent.BlockingDeque {

    // ========== МЕТОДЫ ==========

    protected ForwardingBlockingDeque() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingDeque.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.concurrent.BlockingDeque delegate();

    public int remainingCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.remainingCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putFirst(java.lang.Object arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.putFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putLast(java.lang.Object arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.putLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offerFirst(java.lang.Object arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.offerFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offerLast(java.lang.Object arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.offerLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object takeFirst() throws java.lang.InterruptedException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.takeFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object takeLast() throws java.lang.InterruptedException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.takeLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollFirst(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.pollFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollLast(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.pollLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(java.lang.Object arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object take() throws java.lang.InterruptedException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.take
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object poll(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int drainTo(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.drainTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drainTo(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate, java.util.concurrent.BlockingDeque.drainTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.util.Deque delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Queue delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingDeque.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
