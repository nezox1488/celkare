package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class AbstractEpollStreamChannel$EpollStreamUnsafe extends io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.epoll.AbstractEpollStreamChannel this$0;

    // ========== МЕТОДЫ ==========

    AbstractEpollStreamChannel$EpollStreamUnsafe(io.netty.channel.epoll.AbstractEpollStreamChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.<init>
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.Executor prepareToClose() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.prepareToClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleReadException(io.netty.channel.ChannelPipeline arg0, io.netty.buffer.ByteBuf arg1, java.lang.Throwable arg2, boolean arg3, io.netty.channel.epoll.EpollRecvByteAllocatorHandle arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.channel.ChannelPipeline.fireChannelRead, io.netty.buffer.ByteBuf.release, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.readComplete, io.netty.channel.ChannelPipeline.fireChannelReadComplete
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.channel.epoll.EpollRecvByteAllocatorHandle newEpollHandle(io.netty.channel.RecvByteBufAllocator$ExtendedHandle arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.EpollRecvByteAllocatorStreamingHandle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void epollInReady() {
        // Байткод инструкций: 162
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.config, io.netty.channel.epoll.AbstractEpollStreamChannel.shouldBreakEpollInReady, io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.clearEpollIn0, io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.recvBufAllocHandle, io.netty.channel.epoll.AbstractEpollStreamChannel.isFlagSet и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.this$0, io.netty.channel.epoll.Native.EPOLLET, io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
