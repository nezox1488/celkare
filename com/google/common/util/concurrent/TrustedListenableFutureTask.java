package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/TrustedListenableFutureTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class TrustedListenableFutureTask extends com.google.common.util.concurrent.AbstractFuture$TrustedFuture implements java.util.concurrent.RunnableFuture {

    // ========== ПОЛЯ ==========
    private com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask task;

    // ========== МЕТОДЫ ==========

    static com.google.common.util.concurrent.TrustedListenableFutureTask create(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.TrustedListenableFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.TrustedListenableFutureTask create(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.Executors.callable, com.google.common.util.concurrent.TrustedListenableFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TrustedListenableFutureTask(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.<init>, com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.<init>
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.run
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void afterDone() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$TrustedFuture.afterDone, com.google.common.util.concurrent.TrustedListenableFutureTask.wasInterrupted, com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.interruptTask
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: " (delegate = ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
