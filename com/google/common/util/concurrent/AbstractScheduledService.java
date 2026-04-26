package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractScheduledService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractScheduledService implements com.google.common.util.concurrent.Service {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private final com.google.common.util.concurrent.AbstractService delegate;

    // ========== МЕТОДЫ ==========

    protected AbstractScheduledService() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void runOneIteration() throws java.lang.Exception;

    protected void startUp() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void shutDown() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.util.concurrent.AbstractScheduledService$Scheduler scheduler();

    protected java.util.concurrent.ScheduledExecutorService executor() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$1ThreadFactoryImpl.<init>, java.util.concurrent.Executors.newSingleThreadScheduledExecutor, com.google.common.util.concurrent.AbstractScheduledService$1.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.AbstractScheduledService.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String serviceName() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: " [", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.util.concurrent.AbstractScheduledService.serviceName, java.lang.StringBuilder.append, com.google.common.util.concurrent.AbstractScheduledService.state, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isRunning() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.isRunning
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.util.concurrent.Service$State state() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.state
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addListener(com.google.common.util.concurrent.Service$Listener arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.addListener
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Throwable failureCause() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.failureCause
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.util.concurrent.Service startAsync() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.startAsync
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.util.concurrent.Service stopAsync() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.stopAsync
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void awaitRunning() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.awaitRunning
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitRunning(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.awaitRunning
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.awaitTerminated
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitTerminated(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.awaitTerminated
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.logging.Logger access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.AbstractService access$500(com.google.common.util.concurrent.AbstractScheduledService arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
