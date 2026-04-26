package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/ImmediateEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ImmediateEventExecutor extends io.netty.util.concurrent.AbstractEventExecutor {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    public static final io.netty.util.concurrent.ImmediateEventExecutor INSTANCE;
    private static final io.netty.util.concurrent.FastThreadLocal DELAYED_RUNNABLES;
    private static final io.netty.util.concurrent.FastThreadLocal RUNNING;
    private final io.netty.util.concurrent.Future terminationFuture;

    // ========== МЕТОДЫ ==========

    private ImmediateEventExecutor() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutor.<init>, java.lang.UnsupportedOperationException.<init>, io.netty.util.concurrent.FailedFuture.<init>
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.INSTANCE, io.netty.util.concurrent.ImmediateEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean inEventLoop() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean inEventLoop(java.lang.Thread arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.ImmediateEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.ImmediateEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 134
        // Строковые константы: "command", "Throwable caught while executi...", "Throwable caught while executi..." и еще 2
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.concurrent.FastThreadLocal.get, java.lang.Boolean.booleanValue, java.lang.Boolean.valueOf, io.netty.util.concurrent.FastThreadLocal.set и другие...
        // Доступ к полям: io.netty.util.concurrent.ImmediateEventExecutor.RUNNING, io.netty.util.concurrent.ImmediateEventExecutor.DELAYED_RUNNABLES, io.netty.util.concurrent.ImmediateEventExecutor.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Promise newPromise() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.ImmediateEventExecutor$ImmediatePromise.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ProgressivePromise newProgressivePromise() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.ImmediateEventExecutor$ImmediateProgressivePromise.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
