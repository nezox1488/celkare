package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractScheduledService$ServiceDelegate.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractScheduledService$ServiceDelegate extends com.google.common.util.concurrent.AbstractService {

    // ========== ПОЛЯ ==========
    private volatile java.util.concurrent.Future runningTask;
    private volatile java.util.concurrent.ScheduledExecutorService executorService;
    private final java.util.concurrent.locks.ReentrantLock lock;
    private final java.lang.Runnable task;
    final com.google.common.util.concurrent.AbstractScheduledService this$0;

    // ========== МЕТОДЫ ==========

    private AbstractScheduledService$ServiceDelegate(com.google.common.util.concurrent.AbstractScheduledService arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.<init>, java.util.concurrent.locks.ReentrantLock.<init>, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$Task.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.this$0, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.lock, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void doStart() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService.executor, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$1.<init>, com.google.common.util.concurrent.MoreExecutors.renamingDecorator, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$2.<init>, java.util.concurrent.ScheduledExecutorService.execute
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.this$0, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void doStop() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.Future.cancel, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$3.<init>, java.util.concurrent.ScheduledExecutorService.execute
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.runningTask, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService.toString
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    AbstractScheduledService$ServiceDelegate(com.google.common.util.concurrent.AbstractScheduledService arg0, com.google.common.util.concurrent.AbstractScheduledService$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.locks.ReentrantLock access$200(com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.Future access$300(com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.runningTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.Future access$302(com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate arg0, java.util.concurrent.Future arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.runningTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ScheduledExecutorService access$600(com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Runnable access$700(com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
