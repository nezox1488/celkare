package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ThreadPerChannelEventLoopGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThreadPerChannelEventLoopGroup extends io.netty.util.concurrent.AbstractEventExecutorGroup implements io.netty.channel.EventLoopGroup {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] childArgs;
    private final int maxChannels;
    final java.util.concurrent.Executor executor;
    final java.util.Set activeChildren;
    final java.util.Queue idleChildren;
    private final io.netty.channel.ChannelException tooManyChannels;
    private volatile boolean shuttingDown;
    private final io.netty.util.concurrent.Promise terminationFuture;
    private final io.netty.util.concurrent.FutureListener childTerminationListener;

    // ========== МЕТОДЫ ==========

    protected ThreadPerChannelEventLoopGroup() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ThreadPerChannelEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ThreadPerChannelEventLoopGroup(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.Executors.defaultThreadFactory, io.netty.channel.ThreadPerChannelEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ThreadPerChannelEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.ThreadPerTaskExecutor.<init>, io.netty.channel.ThreadPerChannelEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ThreadPerChannelEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 86
        // Строковые константы: "maxChannels: %d (expected: >= ...", "executor", "too many channels (max: " и еще 1
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.Collections.newSetFromMap, java.util.concurrent.ConcurrentLinkedQueue.<init>, io.netty.util.concurrent.DefaultPromise.<init> и другие...
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren, io.netty.util.concurrent.GlobalEventExecutor.INSTANCE, io.netty.channel.ThreadPerChannelEventLoopGroup.terminationFuture, io.netty.channel.ThreadPerChannelEventLoopGroup.childTerminationListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.EventLoop newChild(java.lang.Object[] arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ThreadPerChannelEventLoop.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.iterator, io.netty.util.internal.ReadOnlyIterator.<init>
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop next() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.EventLoop.shutdownGracefully, java.util.Queue.iterator и другие...
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.shuttingDown, io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.EventLoop.shutdown, java.util.Queue.iterator
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.shuttingDown, io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.EventLoop.isShuttingDown, java.util.Queue.iterator
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.EventLoop.isShutdown, java.util.Queue.iterator
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.EventLoop.isTerminated, java.util.Queue.iterator
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.System.nanoTime, java.util.concurrent.TimeUnit.toNanos, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, java.util.concurrent.TimeUnit.NANOSECONDS, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.ThreadPerChannelEventLoopGroup.nextChild, io.netty.channel.DefaultChannelPromise.<init>, io.netty.channel.EventLoop.register, io.netty.channel.FailedChannelFuture.<init>
        // Доступ к полям: io.netty.util.concurrent.GlobalEventExecutor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ThreadPerChannelEventLoopGroup.nextChild, io.netty.channel.EventLoop.register, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.ThreadPerChannelEventLoopGroup.nextChild, io.netty.channel.EventLoop.register, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.EventLoop nextChild() throws java.lang.Exception {
        // Байткод инструкций: 48
        // Строковые константы: "shutting down"
        // Вызовы методов: java.util.concurrent.RejectedExecutionException.<init>, java.util.Queue.poll, java.util.Set.size, io.netty.channel.ThreadPerChannelEventLoopGroup.newChild, io.netty.channel.EventLoop.terminationFuture
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.shuttingDown, io.netty.channel.ThreadPerChannelEventLoopGroup.idleChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.maxChannels, io.netty.channel.ThreadPerChannelEventLoopGroup.activeChildren, io.netty.channel.ThreadPerChannelEventLoopGroup.tooManyChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.ThreadPerChannelEventLoopGroup.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.Promise access$000(io.netty.channel.ThreadPerChannelEventLoopGroup arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ThreadPerChannelEventLoopGroup.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
