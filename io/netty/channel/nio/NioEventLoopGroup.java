package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/NioEventLoopGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioEventLoopGroup extends io.netty.channel.MultithreadEventLoopGroup {

    // ========== МЕТОДЫ ==========

    public NioEventLoopGroup() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.channels.spi.SelectorProvider.provider, io.netty.channel.nio.NioEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.channels.spi.SelectorProvider.provider, io.netty.channel.nio.NioEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, java.nio.channels.spi.SelectorProvider arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.<init>
        // Доступ к полям: io.netty.channel.DefaultSelectStrategyFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.ThreadFactory arg1, java.nio.channels.spi.SelectorProvider arg2, io.netty.channel.SelectStrategyFactory arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.MultithreadEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, java.nio.channels.spi.SelectorProvider arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.<init>
        // Доступ к полям: io.netty.channel.DefaultSelectStrategyFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, java.nio.channels.spi.SelectorProvider arg2, io.netty.channel.SelectStrategyFactory arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.MultithreadEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.util.concurrent.EventExecutorChooserFactory arg2, java.nio.channels.spi.SelectorProvider arg3, io.netty.channel.SelectStrategyFactory arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.channel.MultithreadEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioEventLoopGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.util.concurrent.EventExecutorChooserFactory arg2, java.nio.channels.spi.SelectorProvider arg3, io.netty.channel.SelectStrategyFactory arg4, io.netty.util.concurrent.RejectedExecutionHandler arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.MultithreadEventLoopGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIoRatio(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.nio.NioEventLoop.setIoRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rebuildSelectors() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.nio.NioEventLoop.rebuildSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.EventLoop newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.SelectStrategyFactory.newSelectStrategy, io.netty.channel.nio.NioEventLoop.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.util.concurrent.EventExecutor newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.nio.NioEventLoopGroup.newChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
