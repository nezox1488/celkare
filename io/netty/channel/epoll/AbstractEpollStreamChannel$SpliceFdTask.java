package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractEpollStreamChannel$SpliceFdTask extends io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.unix.FileDescriptor field193;
    private final io.netty.channel.ChannelPromise promise;
    private final int offset;
    static final boolean $assertionsDisabled;
    final io.netty.channel.epoll.AbstractEpollStreamChannel this$0;

    // ========== МЕТОДЫ ==========

    AbstractEpollStreamChannel$SpliceFdTask(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.unix.FileDescriptor arg1, int arg2, int arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.<init>
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.this$0, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.fd, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.promise, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean spliceIn(io.netty.channel.RecvByteBufAllocator$Handle arg0) {
        // Байткод инструкций: 116
        // Числовые константы: 2147483647, -1
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.unix.FileDescriptor.pipe и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.this$0, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.len, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.promise, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceFdTask.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
