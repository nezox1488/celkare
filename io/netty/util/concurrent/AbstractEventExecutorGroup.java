package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/AbstractEventExecutorGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEventExecutorGroup implements io.netty.util.concurrent.EventExecutorGroup {

    // ========== МЕТОДЫ ==========

    public AbstractEventExecutorGroup() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future shutdownGracefully() {
        // Байткод инструкций: 6
        // Числовые константы: 2, 15
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.shutdownGracefully
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void shutdown();

    public java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.shutdown, java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List invokeAll(java.util.Collection arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.invokeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List invokeAll(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.invokeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.invokeAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.invokeAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.next, io.netty.util.concurrent.EventExecutor.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
