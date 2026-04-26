package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractScheduledService$CustomScheduler$ReschedulableCallable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractScheduledService$CustomScheduler$ReschedulableCallable extends com.google.common.util.concurrent.ForwardingFuture implements java.util.concurrent.Callable {

    // ========== ПОЛЯ ==========
    private final java.lang.Runnable wrappedRunnable;
    private final java.util.concurrent.ScheduledExecutorService executor;
    private final com.google.common.util.concurrent.AbstractService service;
    private final java.util.concurrent.locks.ReentrantLock lock;
    private java.util.concurrent.Future currentFuture;
    final com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler this$0;

    // ========== МЕТОДЫ ==========

    AbstractScheduledService$CustomScheduler$ReschedulableCallable(com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler arg0, com.google.common.util.concurrent.AbstractService arg1, java.util.concurrent.ScheduledExecutorService arg2, java.lang.Runnable arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.<init>, java.util.concurrent.locks.ReentrantLock.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.this$0, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.lock, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.wrappedRunnable, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.executor, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Void call() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Runnable.run, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.reschedule
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.wrappedRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reschedule() {
        // Байткод инструкций: 70
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler.getNextSchedule, com.google.common.util.concurrent.AbstractService.notifyFailed, java.util.concurrent.locks.ReentrantLock.lock, java.util.concurrent.Future.isCancelled, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$Schedule.access$800 и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.this$0, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.service, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.lock, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.currentFuture, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lock, java.util.concurrent.Future.cancel, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.lock, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.currentFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lock, java.util.concurrent.Future.isCancelled, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.lock, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.currentFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.concurrent.Future delegate() {
        // Байткод инструкций: 5
        // Строковые константы: "Only cancel and isCancelled is..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object call() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.call
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
