package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/InterruptibleTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class InterruptibleTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private volatile java.lang.Thread runner;
    private volatile boolean doneInterrupting;
    private static final com.google.common.util.concurrent.InterruptibleTask$AtomicHelper ATOMIC_HELPER;
    private static final java.util.logging.Logger log;

    // ========== МЕТОДЫ ==========

    InterruptibleTask() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void run() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Thread.currentThread, com.google.common.util.concurrent.InterruptibleTask$AtomicHelper.compareAndSetRunner, com.google.common.util.concurrent.InterruptibleTask.runInterruptibly, com.google.common.util.concurrent.InterruptibleTask.wasInterrupted, java.lang.Thread.yield
        // Доступ к полям: com.google.common.util.concurrent.InterruptibleTask.ATOMIC_HELPER, com.google.common.util.concurrent.InterruptibleTask.doneInterrupting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void runInterruptibly();

    abstract boolean wasInterrupted();

    final void interruptTask() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Thread.interrupt
        // Доступ к полям: com.google.common.util.concurrent.InterruptibleTask.runner, com.google.common.util.concurrent.InterruptibleTask.doneInterrupting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Thread access$200(com.google.common.util.concurrent.InterruptibleTask arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.InterruptibleTask.runner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Thread access$202(com.google.common.util.concurrent.InterruptibleTask arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.InterruptibleTask.runner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
