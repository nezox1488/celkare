package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEpollStreamChannel$SpliceInTask {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelPromise promise;
    int len;
    final io.netty.channel.epoll.AbstractEpollStreamChannel this$0;

    // ========== МЕТОДЫ ==========

    protected AbstractEpollStreamChannel$SpliceInTask(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, int arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.this$0, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.promise, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean spliceIn(io.netty.channel.RecvByteBufAllocator$Handle arg0);

    protected final int spliceIn(io.netty.channel.unix.FileDescriptor arg0, io.netty.channel.RecvByteBufAllocator$Handle arg1) throws java.io.IOException {
        // Байткод инструкций: 37
        // Числовые константы: -1, -1
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator$Handle.guess, java.lang.Math.min, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.Native.splice
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.len, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.this$0, io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
