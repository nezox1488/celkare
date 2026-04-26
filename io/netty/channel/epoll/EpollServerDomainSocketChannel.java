package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollServerDomainSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class EpollServerDomainSocketChannel extends io.netty.channel.epoll.AbstractEpollServerChannel implements io.netty.channel.unix.ServerDomainSocketChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.channel.epoll.EpollServerChannelConfig config;
    private volatile io.netty.channel.unix.DomainSocketAddress local;

    // ========== МЕТОДЫ ==========

    public EpollServerDomainSocketChannel() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketDomain, io.netty.channel.epoll.AbstractEpollServerChannel.<init>, io.netty.channel.epoll.EpollServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollServerDomainSocketChannel(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.<init>, io.netty.channel.epoll.EpollServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollServerDomainSocketChannel(io.netty.channel.epoll.LinuxSocket arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.<init>, io.netty.channel.epoll.EpollServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollServerDomainSocketChannel(io.netty.channel.epoll.LinuxSocket arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.<init>, io.netty.channel.epoll.EpollServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.Channel newChildChannel(int arg0, byte[] arg1, int arg2, int arg3) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.unix.Socket.<init>, io.netty.channel.epoll.EpollDomainSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.unix.DomainSocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.bind, io.netty.channel.epoll.EpollServerChannelConfig.getBacklog, io.netty.channel.epoll.LinuxSocket.listen
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.socket, io.netty.channel.epoll.EpollServerDomainSocketChannel.config, io.netty.channel.epoll.EpollServerDomainSocketChannel.local, io.netty.channel.epoll.EpollServerDomainSocketChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 62
        // Строковые константы: "Failed to delete a domain sock...", "Failed to delete a domain sock..."
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.doClose, io.netty.channel.unix.DomainSocketAddress.path, java.io.File.<init>, java.io.File.delete, io.netty.util.internal.logging.InternalLogger.isDebugEnabled и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.local, io.netty.channel.epoll.EpollServerDomainSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.epoll.EpollServerChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerDomainSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerDomainSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerDomainSocketChannel.localAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
