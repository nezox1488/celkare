package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors$DirectExecutorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreExecutors$DirectExecutorService extends com.google.common.util.concurrent.AbstractListeningExecutorService {

    // ========== ПОЛЯ ==========
    private final java.lang.Object lock;
    private int runningTasks;
    private boolean shutdown;

    // ========== МЕТОДЫ ==========

    private MoreExecutors$DirectExecutorService() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.util.concurrent.AbstractListeningExecutorService.<init>, java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.runningTasks, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.startTask, java.lang.Runnable.run, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.endTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShutdown() {
        // Байткод инструкций: 19
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void shutdown() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.runningTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown, java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 28
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.runningTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.TimeUnit.timedWait и другие...
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.runningTasks, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void startTask() {
        // Байткод инструкций: 34
        // Строковые константы: "Executor already shutdown"
        // Вызовы методов: java.util.concurrent.RejectedExecutionException.<init>
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.shutdown, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.runningTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void endTask() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.lock, com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.runningTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    MoreExecutors$DirectExecutorService(com.google.common.util.concurrent.MoreExecutors$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$DirectExecutorService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
