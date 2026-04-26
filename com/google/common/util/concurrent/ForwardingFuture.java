package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ForwardingFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingFuture extends com.google.common.collect.ForwardingObject implements java.util.concurrent.Future {

    // ========== МЕТОДЫ ==========

    protected ForwardingFuture() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.concurrent.Future delegate();

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.delegate, java.util.concurrent.Future.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.delegate, java.util.concurrent.Future.isCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.delegate, java.util.concurrent.Future.isDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.delegate, java.util.concurrent.Future.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.delegate, java.util.concurrent.Future.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
