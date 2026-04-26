package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/SerializingExecutor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SerializingExecutor implements java.util.concurrent.Executor {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger log;
    private final java.util.concurrent.Executor executor;
    private final java.util.Deque queue;
    private boolean isWorkerRunning;
    private int suspensions;
    private final java.lang.Object internalLock;

    // ========== МЕТОДЫ ==========

    public SerializingExecutor(java.util.concurrent.Executor arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.queue, com.google.common.util.concurrent.SerializingExecutor.isWorkerRunning, com.google.common.util.concurrent.SerializingExecutor.suspensions, com.google.common.util.concurrent.SerializingExecutor.internalLock, com.google.common.util.concurrent.SerializingExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Deque.add, com.google.common.util.concurrent.SerializingExecutor.startQueueWorker
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.internalLock, com.google.common.util.concurrent.SerializingExecutor.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void executeFirst(java.lang.Runnable arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Deque.addFirst, com.google.common.util.concurrent.SerializingExecutor.startQueueWorker
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.internalLock, com.google.common.util.concurrent.SerializingExecutor.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void suspend() {
        // Байткод инструкций: 25
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.internalLock, com.google.common.util.concurrent.SerializingExecutor.suspensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resume() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.util.concurrent.SerializingExecutor.startQueueWorker
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.internalLock, com.google.common.util.concurrent.SerializingExecutor.suspensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void startQueueWorker() {
        // Байткод инструкций: 114
        // Вызовы методов: java.util.Deque.peek, com.google.common.util.concurrent.SerializingExecutor$QueueWorker.<init>, java.util.concurrent.Executor.execute и другие...
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.internalLock, com.google.common.util.concurrent.SerializingExecutor.queue, com.google.common.util.concurrent.SerializingExecutor.suspensions, com.google.common.util.concurrent.SerializingExecutor.isWorkerRunning, com.google.common.util.concurrent.SerializingExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object access$100(com.google.common.util.concurrent.SerializingExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.internalLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$202(com.google.common.util.concurrent.SerializingExecutor arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.isWorkerRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$300(com.google.common.util.concurrent.SerializingExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.suspensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Deque access$400(com.google.common.util.concurrent.SerializingExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.logging.Logger access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.SerializingExecutor.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
