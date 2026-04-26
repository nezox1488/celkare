package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/SingleThreadEventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SingleThreadEventLoop extends io.netty.util.concurrent.SingleThreadEventExecutor implements io.netty.channel.EventLoop {

    // ========== ПОЛЯ ==========
    protected static final int DEFAULT_MAX_PENDING_TASKS;
    private final java.util.Queue tailTasks;

    // ========== МЕТОДЫ ==========

    protected SingleThreadEventLoop(io.netty.channel.EventLoopGroup arg0, java.util.concurrent.ThreadFactory arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.SingleThreadEventLoop.<init>
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SingleThreadEventLoop(io.netty.channel.EventLoopGroup arg0, java.util.concurrent.Executor arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.SingleThreadEventLoop.<init>
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SingleThreadEventLoop(io.netty.channel.EventLoopGroup arg0, java.util.concurrent.ThreadFactory arg1, boolean arg2, int arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.<init>, io.netty.channel.SingleThreadEventLoop.newTaskQueue
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SingleThreadEventLoop(io.netty.channel.EventLoopGroup arg0, java.util.concurrent.Executor arg1, boolean arg2, int arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.<init>, io.netty.channel.SingleThreadEventLoop.newTaskQueue
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.EventLoopGroup parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop next() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.<init>, io.netty.channel.SingleThreadEventLoop.register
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
        // Байткод инструкций: 23
        // Строковые константы: "channel", "promise"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void executeAfterEventLoopIteration(java.lang.Runnable arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "task"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.SingleThreadEventLoop.isShutdown, io.netty.channel.SingleThreadEventLoop.reject, java.util.Queue.offer, io.netty.channel.SingleThreadEventLoop.wakesUpForTask
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean removeAfterEventLoopIterationTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "task"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Queue.remove
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean wakesUpForTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void afterRunningAllTasks() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.runAllTasksFrom
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasTasks() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.hasTasks, java.util.Queue.isEmpty
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int pendingTasks() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.pendingTasks, java.util.Queue.size
        // Доступ к полям: io.netty.channel.SingleThreadEventLoop.tailTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.util.concurrent.EventExecutorGroup parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
