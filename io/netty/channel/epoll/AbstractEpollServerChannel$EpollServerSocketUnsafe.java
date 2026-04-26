package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractEpollServerChannel$EpollServerSocketUnsafe extends io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe {

    // ========== ПОЛЯ ==========
    private final byte[] acceptedAddress;
    static final boolean $assertionsDisabled;
    final io.netty.channel.epoll.AbstractEpollServerChannel this$0;

    // ========== МЕТОДЫ ==========

    AbstractEpollServerChannel$EpollServerSocketUnsafe(io.netty.channel.epoll.AbstractEpollServerChannel arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.<init>
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollServerChannel$EpollServerSocketUnsafe.this$0, io.netty.channel.epoll.AbstractEpollServerChannel$EpollServerSocketUnsafe.acceptedAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void epollInReady() {
        // Байткод инструкций: 120
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.epoll.AbstractEpollServerChannel.config, io.netty.channel.epoll.AbstractEpollServerChannel.shouldBreakEpollInReady и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollServerChannel$EpollServerSocketUnsafe.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollServerChannel$EpollServerSocketUnsafe.this$0, io.netty.channel.epoll.Native.EPOLLET, io.netty.channel.epoll.AbstractEpollServerChannel.socket, io.netty.channel.epoll.AbstractEpollServerChannel$EpollServerSocketUnsafe.acceptedAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
