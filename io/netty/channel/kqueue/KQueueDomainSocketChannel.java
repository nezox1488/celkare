package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueDomainSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueDomainSocketChannel extends io.netty.channel.kqueue.AbstractKQueueStreamChannel implements io.netty.channel.unix.DomainSocketChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.kqueue.KQueueDomainSocketChannelConfig config;
    private volatile io.netty.channel.unix.DomainSocketAddress local;
    private volatile io.netty.channel.unix.DomainSocketAddress remote;

    // ========== МЕТОДЫ ==========

    public KQueueDomainSocketChannel() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketDomain, io.netty.channel.kqueue.AbstractKQueueStreamChannel.<init>, io.netty.channel.kqueue.KQueueDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueDomainSocketChannel(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.kqueue.KQueueDomainSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueDomainSocketChannel(io.netty.channel.Channel arg0, io.netty.channel.kqueue.BsdSocket arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.<init>, io.netty.channel.kqueue.KQueueDomainSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.unix.DomainSocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.unix.DomainSocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.bind
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.socket, io.netty.channel.kqueue.KQueueDomainSocketChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.kqueue.KQueueDomainSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.doConnect
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.local, io.netty.channel.kqueue.KQueueDomainSocketChannel.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.unix.DomainSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int doWriteSingle(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.kqueue.BsdSocket.sendFd, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.kqueue.AbstractKQueueStreamChannel.doWriteSingle
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.filterOutboundMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.PeerCredentials peerCredentials() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.getPeerCredentials
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.remoteAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.localAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
