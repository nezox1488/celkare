package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ThreadPerChannelEventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThreadPerChannelEventLoop extends io.netty.channel.SingleThreadEventLoop {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ThreadPerChannelEventLoopGroup parent;
    private io.netty.channel.Channel field129;

    // ========== МЕТОДЫ ==========

    public ThreadPerChannelEventLoop(io.netty.channel.ThreadPerChannelEventLoopGroup arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.<init>
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.executor, io.netty.channel.ThreadPerChannelEventLoop.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.register, io.netty.channel.ThreadPerChannelEventLoop$1.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.register, io.netty.channel.ThreadPerChannelEventLoop$2.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void run() {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.channel.ThreadPerChannelEventLoop.takeTask, java.lang.Runnable.run, io.netty.channel.ThreadPerChannelEventLoop.updateLastExecutionTime, io.netty.channel.ThreadPerChannelEventLoop.isShuttingDown, io.netty.channel.Channel.unsafe
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoop.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void deregister() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Set.remove, java.util.Queue.add
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoop.ch, io.netty.channel.ThreadPerChannelEventLoop.parent, io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.Channel access$002(io.netty.channel.ThreadPerChannelEventLoop arg0, io.netty.channel.Channel arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoop.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
