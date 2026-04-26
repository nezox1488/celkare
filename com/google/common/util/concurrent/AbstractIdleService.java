package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractIdleService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractIdleService implements com.google.common.util.concurrent.Service {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.Supplier threadNameSupplier;
    private final com.google.common.util.concurrent.Service delegate;

    // ========== МЕТОДЫ ==========

    protected AbstractIdleService() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.google.common.util.concurrent.AbstractIdleService$ThreadNameSupplier.<init>, com.google.common.util.concurrent.AbstractIdleService$DelegateService.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.threadNameSupplier, com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void startUp() throws java.lang.Exception;

    protected abstract void shutDown() throws java.lang.Exception;

    protected java.util.concurrent.Executor executor() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractIdleService$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: " [", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.util.concurrent.AbstractIdleService.serviceName, java.lang.StringBuilder.append, com.google.common.util.concurrent.AbstractIdleService.state, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isRunning() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Service.isRunning
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.util.concurrent.Service$State state() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Service.state
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addListener(com.google.common.util.concurrent.Service$Listener arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Service.addListener
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Throwable failureCause() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Service.failureCause
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.util.concurrent.Service startAsync() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Service.startAsync
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.util.concurrent.Service stopAsync() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Service.stopAsync
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void awaitRunning() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Service.awaitRunning
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitRunning(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Service.awaitRunning
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Service.awaitTerminated
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void awaitTerminated(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Service.awaitTerminated
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String serviceName() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Supplier access$200(com.google.common.util.concurrent.AbstractIdleService arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractIdleService.threadNameSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
