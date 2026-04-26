package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/DefaultShutdownCallbackRegistry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultShutdownCallbackRegistry implements org.apache.logging.log4j.core.util.ShutdownCallbackRegistry, org.apache.logging.log4j.core.LifeCycle2, java.lang.Runnable {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private final java.util.concurrent.atomic.AtomicReference state;
    private final java.util.concurrent.ThreadFactory threadFactory;
    private final java.util.Collection hooks;
    private java.lang.ref.Reference shutdownHookRef;

    // ========== МЕТОДЫ ==========

    public DefaultShutdownCallbackRegistry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.Executors.defaultThreadFactory, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DefaultShutdownCallbackRegistry(java.util.concurrent.ThreadFactory arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.hooks, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.threadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 63
        // Строковые константы: "Caught exception executing shu...", "Caught exception ", " logging exception "
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Runnable.run и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state, org.apache.logging.log4j.core.LifeCycle$State.STARTED, org.apache.logging.log4j.core.LifeCycle$State.STOPPING, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.hooks, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.util.Cancellable addShutdownCallback(java.lang.Runnable arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Cannot add new shutdown hook a..."
        // Вызовы методов: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.isStarted, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry$RegisteredCancellable.<init>, java.util.Collection.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.hooks, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initialize() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet, java.util.concurrent.ThreadFactory.newThread, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.addShutdownHook, java.util.concurrent.atomic.AtomicReference.set, org.apache.logging.log4j.Logger.catching
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.LifeCycle$State.STARTING, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.threadFactory, org.apache.logging.log4j.core.LifeCycle$State.STARTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addShutdownHook(java.lang.Thread arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.ref.WeakReference.<init>, java.lang.Runtime.getRuntime, java.lang.Runtime.addShutdownHook
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.shutdownHookRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.stop
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.DEFAULT_STOP_TIMEUNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.removeShutdownHook, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state, org.apache.logging.log4j.core.LifeCycle$State.STARTED, org.apache.logging.log4j.core.LifeCycle$State.STOPPING, org.apache.logging.log4j.core.LifeCycle$State.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void removeShutdownHook() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ref.Reference.get, java.lang.Runtime.getRuntime, java.lang.Runtime.removeShutdownHook, java.lang.ref.Reference.enqueue
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.shutdownHookRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LifeCycle$State getState() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isStarted() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state, org.apache.logging.log4j.core.LifeCycle$State.STARTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStopped() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.state, org.apache.logging.log4j.core.LifeCycle$State.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
