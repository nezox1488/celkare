package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ImmediateFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ImmediateFuture implements com.google.common.util.concurrent.ListenableFuture {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger log;

    // ========== МЕТОДЫ ==========

    ImmediateFuture() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Runnable was null.", "Executor was null.", "RuntimeException while executi..." и еще 1
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.Executor.execute, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.util.concurrent.ImmediateFuture.log, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.lang.Object get() throws java.util.concurrent.ExecutionException;

    public java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.ImmediateFuture.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
