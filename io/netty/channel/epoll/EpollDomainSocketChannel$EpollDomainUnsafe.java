package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class EpollDomainSocketChannel$EpollDomainUnsafe extends io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.epoll.EpollDomainSocketChannel this$0;

    // ========== МЕТОДЫ ==========

    private EpollDomainSocketChannel$EpollDomainUnsafe(io.netty.channel.epoll.EpollDomainSocketChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void epollInReady() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.config, io.netty.channel.epoll.EpollDomainSocketChannelConfig.getReadMode, io.netty.channel.unix.DomainSocketReadMode.ordinal, io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.epollInReady, io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.epollInReadFd
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel$1.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode, io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void epollInReadFd() {
        // Байткод инструкций: 108
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isInputShutdown, io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.clearEpollIn0, io.netty.channel.epoll.EpollDomainSocketChannel.config, io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.recvBufAllocHandle, io.netty.channel.epoll.EpollDomainSocketChannel.isFlagSet и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.this$0, io.netty.channel.epoll.EpollDomainSocketChannel.socket, io.netty.channel.epoll.Native.EPOLLET, io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollDomainSocketChannel$EpollDomainUnsafe(io.netty.channel.epoll.EpollDomainSocketChannel arg0, io.netty.channel.epoll.EpollDomainSocketChannel$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
