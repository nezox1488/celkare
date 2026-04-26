package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/BackgroundInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class BackgroundInitializer implements org.apache.commons.lang3.concurrent.ConcurrentInitializer {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.ExecutorService externalExecutor;
    private java.util.concurrent.ExecutorService executor;
    private java.util.concurrent.Future future;

    // ========== МЕТОДЫ ==========

    protected BackgroundInitializer() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BackgroundInitializer(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.concurrent.BackgroundInitializer.setExternalExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized java.util.concurrent.ExecutorService getExternalExecutor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BackgroundInitializer.externalExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean isStarted() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.commons.lang3.concurrent.BackgroundInitializer.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized void setExternalExecutor(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Cannot set ExecutorService aft..."
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.isStarted, java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.BackgroundInitializer.externalExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean start() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.isStarted, org.apache.commons.lang3.concurrent.BackgroundInitializer.getExternalExecutor, org.apache.commons.lang3.concurrent.BackgroundInitializer.createExecutor, org.apache.commons.lang3.concurrent.BackgroundInitializer.createTask, java.util.concurrent.ExecutorService.submit
        // Доступ к полям: org.apache.commons.lang3.concurrent.BackgroundInitializer.executor, org.apache.commons.lang3.concurrent.BackgroundInitializer.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() throws org.apache.commons.lang3.concurrent.ConcurrentException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.getFuture, java.util.concurrent.Future.get, org.apache.commons.lang3.concurrent.ConcurrentUtils.handleCause, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.util.concurrent.Future getFuture() {
        // Байткод инструкций: 12
        // Строковые константы: "start() must be called first!"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.BackgroundInitializer.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final synchronized java.util.concurrent.ExecutorService getActiveExecutor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BackgroundInitializer.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int getTaskCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract java.lang.Object initialize() throws java.lang.Exception;

    private java.util.concurrent.Callable createTask(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer$InitializationTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.concurrent.ExecutorService createExecutor() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.getTaskCount, java.util.concurrent.Executors.newFixedThreadPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
