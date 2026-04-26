package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/MultithreadEventLoopGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MultithreadEventLoopGroup extends io.netty.util.concurrent.MultithreadEventExecutorGroup implements io.netty.channel.EventLoopGroup {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int DEFAULT_EVENT_LOOP_THREADS;

    // ========== МЕТОДЫ ==========

    protected MultithreadEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.MultithreadEventExecutorGroup.<init>
        // Доступ к полям: io.netty.channel.MultithreadEventLoopGroup.DEFAULT_EVENT_LOOP_THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MultithreadEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.MultithreadEventExecutorGroup.<init>
        // Доступ к полям: io.netty.channel.MultithreadEventLoopGroup.DEFAULT_EVENT_LOOP_THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MultithreadEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.util.concurrent.EventExecutorChooserFactory arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.concurrent.MultithreadEventExecutorGroup.<init>
        // Доступ к полям: io.netty.channel.MultithreadEventLoopGroup.DEFAULT_EVENT_LOOP_THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.ThreadFactory newDefaultThreadFactory() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop next() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.MultithreadEventExecutorGroup.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.channel.EventLoop newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception;

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.MultithreadEventLoopGroup.next, io.netty.channel.EventLoop.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.MultithreadEventLoopGroup.next, io.netty.channel.EventLoop.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.MultithreadEventLoopGroup.next, io.netty.channel.EventLoop.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.util.concurrent.EventExecutor newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.MultithreadEventLoopGroup.newChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.MultithreadEventLoopGroup.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
