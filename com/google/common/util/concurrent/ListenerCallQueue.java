package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ListenerCallQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ListenerCallQueue implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private final java.lang.Object listener;
    private final java.util.concurrent.Executor executor;
    private final java.util.Queue waitQueue;
    private boolean isThreadScheduled;

    // ========== МЕТОДЫ ==========

    ListenerCallQueue(java.lang.Object arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Queues.newArrayDeque, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.ListenerCallQueue.waitQueue, com.google.common.util.concurrent.ListenerCallQueue.listener, com.google.common.util.concurrent.ListenerCallQueue.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void add(com.google.common.util.concurrent.ListenerCallQueue$Callback arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Queue.add
        // Доступ к полям: com.google.common.util.concurrent.ListenerCallQueue.waitQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void execute() {
        // Байткод инструкций: 81
        // Строковые константы: "Exception while running callba...", " on "
        // Вызовы методов: java.util.concurrent.Executor.execute, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.logging.Logger.log и другие...
        // Доступ к полям: com.google.common.util.concurrent.ListenerCallQueue.isThreadScheduled, com.google.common.util.concurrent.ListenerCallQueue.executor, com.google.common.util.concurrent.ListenerCallQueue.logger, java.util.logging.Level.SEVERE, com.google.common.util.concurrent.ListenerCallQueue.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 121
        // Строковые константы: "Exception while executing call...", "."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.util.Queue.poll, com.google.common.util.concurrent.ListenerCallQueue$Callback.call, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.common.util.concurrent.ListenerCallQueue.isThreadScheduled, com.google.common.util.concurrent.ListenerCallQueue.waitQueue, com.google.common.util.concurrent.ListenerCallQueue.listener, com.google.common.util.concurrent.ListenerCallQueue.logger, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
