package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueEventLoopGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueEventLoopGroup extends io.netty.channel.MultithreadEventLoopGroup {

    // ========== МЕТОДЫ ==========

    public KQueueEventLoopGroup() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, io.netty.channel.SelectStrategyFactory arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // Доступ к полям: io.netty.channel.DefaultSelectStrategyFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, io.netty.channel.SelectStrategyFactory arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.<init>
        // Доступ к полям: io.netty.channel.DefaultSelectStrategyFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, int arg2, io.netty.channel.SelectStrategyFactory arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.MultithreadEventLoopGroup.<init>, io.netty.channel.kqueue.KQueue.ensureAvailability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.channel.SelectStrategyFactory arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.MultithreadEventLoopGroup.<init>, io.netty.channel.kqueue.KQueue.ensureAvailability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.util.concurrent.EventExecutorChooserFactory arg2, io.netty.channel.SelectStrategyFactory arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.MultithreadEventLoopGroup.<init>, io.netty.channel.kqueue.KQueue.ensureAvailability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.util.concurrent.EventExecutorChooserFactory arg2, io.netty.channel.SelectStrategyFactory arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.channel.MultithreadEventLoopGroup.<init>, io.netty.channel.kqueue.KQueue.ensureAvailability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIoRatio(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.kqueue.KQueueEventLoop.setIoRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.EventLoop newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.intValue, io.netty.channel.SelectStrategyFactory.newSelectStrategy, io.netty.channel.kqueue.KQueueEventLoop.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.util.concurrent.EventExecutor newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoopGroup.newChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
