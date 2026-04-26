package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollDomainSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class EpollDomainSocketChannel extends io.netty.channel.epoll.AbstractEpollStreamChannel implements io.netty.channel.unix.DomainSocketChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.epoll.EpollDomainSocketChannelConfig config;
    private volatile io.netty.channel.unix.DomainSocketAddress local;
    private volatile io.netty.channel.unix.DomainSocketAddress remote;

    // ========== МЕТОДЫ ==========

    public EpollDomainSocketChannel() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketDomain, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, io.netty.channel.epoll.EpollDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollDomainSocketChannel(io.netty.channel.Channel arg0, io.netty.channel.unix.FileDescriptor arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, io.netty.channel.epoll.EpollDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollDomainSocketChannel(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, io.netty.channel.epoll.EpollDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollDomainSocketChannel(io.netty.channel.Channel arg0, io.netty.channel.epoll.LinuxSocket arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, io.netty.channel.epoll.EpollDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollDomainSocketChannel(int arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, io.netty.channel.epoll.EpollDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel$EpollDomainUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.unix.DomainSocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.unix.DomainSocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.bind
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.socket, io.netty.channel.epoll.EpollDomainSocketChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.epoll.EpollDomainSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.doConnect
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.local, io.netty.channel.epoll.EpollDomainSocketChannel.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.unix.DomainSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int doWriteSingle(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.LinuxSocket.sendFd, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteSingle
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.filterOutboundMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.PeerCredentials peerCredentials() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.getPeerCredentials
        // Доступ к полям: io.netty.channel.epoll.EpollDomainSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.remoteAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.localAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
