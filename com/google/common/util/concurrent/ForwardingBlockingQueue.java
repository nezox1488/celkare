package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ForwardingBlockingQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingBlockingQueue extends com.google.common.collect.ForwardingQueue implements java.util.concurrent.BlockingQueue {

    // ========== МЕТОДЫ ==========

    protected ForwardingBlockingQueue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.concurrent.BlockingQueue delegate();

    public int drainTo(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.drainTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drainTo(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.drainTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean offer(java.lang.Object arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object poll(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remainingCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.remainingCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object take() throws java.lang.InterruptedException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate, java.util.concurrent.BlockingQueue.take
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Queue delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingBlockingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
