package io.netty.channel.embedded;

// Декомпилировано с демаппингом из: io/netty/channel/embedded/EmbeddedEventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class EmbeddedEventLoop extends io.netty.util.concurrent.AbstractScheduledEventExecutor implements io.netty.channel.EventLoop {

    // ========== ПОЛЯ ==========
    private final java.util.Queue tasks;

    // ========== МЕТОДЫ ==========

    EmbeddedEventLoop() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedEventLoop.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.EventLoopGroup parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop next() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "command"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Queue.add
        // Доступ к полям: io.netty.channel.embedded.EmbeddedEventLoop.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runTasks() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Queue.poll, java.lang.Runnable.run
        // Доступ к полям: io.netty.channel.embedded.EmbeddedEventLoop.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long runScheduledTasks() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.nanoTime, io.netty.channel.embedded.EmbeddedEventLoop.pollScheduledTask, io.netty.channel.embedded.EmbeddedEventLoop.nextScheduledTaskNano, java.lang.Runnable.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long nextScheduledTask() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.embedded.EmbeddedEventLoop.nextScheduledTaskNano
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void cancelScheduledTasks() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.cancelScheduledTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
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

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.<init>, io.netty.channel.embedded.EmbeddedEventLoop.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.ChannelPromise.channel, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.embedded.EmbeddedEventLoop.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutorGroup parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.embedded.EmbeddedEventLoop.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
