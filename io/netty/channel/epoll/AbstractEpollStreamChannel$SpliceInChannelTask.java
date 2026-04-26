package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractEpollStreamChannel$SpliceInChannelTask extends io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.epoll.AbstractEpollStreamChannel field129;
    static final boolean $assertionsDisabled;
    final io.netty.channel.epoll.AbstractEpollStreamChannel this$0;

    // ========== МЕТОДЫ ==========

    AbstractEpollStreamChannel$SpliceInChannelTask(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.epoll.AbstractEpollStreamChannel arg1, int arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.<init>
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.this$0, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.cause, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean spliceIn(io.netty.channel.RecvByteBufAllocator$Handle arg0) {
        // Байткод инструкций: 131
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.epoll.AbstractEpollStreamChannel.access$600 и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.ch, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.len, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.promise, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInChannelTask.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
