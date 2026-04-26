package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/FailedFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class FailedFuture extends io.netty.util.concurrent.CompleteFuture {

    // ========== ПОЛЯ ==========
    private final java.lang.Throwable cause;

    // ========== МЕТОДЫ ==========

    public FailedFuture(io.netty.util.concurrent.EventExecutor arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "cause"
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.concurrent.FailedFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable cause() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.FailedFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSuccess() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future sync() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.util.concurrent.FailedFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future syncUninterruptibly() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.util.concurrent.FailedFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getNow() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
