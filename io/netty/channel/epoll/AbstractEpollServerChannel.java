package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollServerChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEpollServerChannel extends io.netty.channel.epoll.AbstractEpollChannel implements io.netty.channel.ServerChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;

    // ========== МЕТОДЫ ==========

    protected AbstractEpollServerChannel(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.AbstractEpollServerChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollServerChannel(io.netty.channel.epoll.LinuxSocket arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.isSoErrorZero, io.netty.channel.epoll.AbstractEpollServerChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollServerChannel(io.netty.channel.epoll.LinuxSocket arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.<init>
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollServerChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.InetSocketAddress remoteAddress0() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel$EpollServerSocketUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract io.netty.channel.Channel newChildChannel(int arg0, byte[] arg1, int arg2, int arg3) throws java.lang.Exception;

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.remoteAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
