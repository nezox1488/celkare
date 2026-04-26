package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/PromiseTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class PromiseTask extends io.netty.util.concurrent.DefaultPromise implements java.util.concurrent.RunnableFuture {

    // ========== ПОЛЯ ==========
    protected final java.util.concurrent.Callable task;

    // ========== МЕТОДЫ ==========

    static java.util.concurrent.Callable toCallable(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.PromiseTask$RunnableAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PromiseTask(io.netty.util.concurrent.EventExecutor arg0, java.lang.Runnable arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.toCallable, io.netty.util.concurrent.PromiseTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PromiseTask(io.netty.util.concurrent.EventExecutor arg0, java.util.concurrent.Callable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.<init>
        // Доступ к полям: io.netty.util.concurrent.PromiseTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.System.identityHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void run() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.setUncancellableInternal, java.util.concurrent.Callable.call, io.netty.util.concurrent.PromiseTask.setSuccessInternal, io.netty.util.concurrent.PromiseTask.setFailureInternal
        // Доступ к полям: io.netty.util.concurrent.PromiseTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.concurrent.Promise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.concurrent.Promise setFailureInternal(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean tryFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean tryFailureInternal(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.tryFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final io.netty.util.concurrent.Promise setSuccess(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.concurrent.Promise setSuccessInternal(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean trySuccess(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean trySuccessInternal(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.trySuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean setUncancellable() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean setUncancellableInternal() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setUncancellable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.StringBuilder toStringBuilder() {
        // Байткод инструкций: 19
        // Строковые константы: " task: "
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.toStringBuilder, java.lang.StringBuilder.length, java.lang.StringBuilder.setCharAt, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.util.concurrent.PromiseTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
