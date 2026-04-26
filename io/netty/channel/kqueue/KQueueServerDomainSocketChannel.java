package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueServerDomainSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueServerDomainSocketChannel extends io.netty.channel.kqueue.AbstractKQueueServerChannel implements io.netty.channel.unix.ServerDomainSocketChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.channel.kqueue.KQueueServerChannelConfig config;
    private volatile io.netty.channel.unix.DomainSocketAddress local;

    // ========== МЕТОДЫ ==========

    public KQueueServerDomainSocketChannel() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketDomain, io.netty.channel.kqueue.AbstractKQueueServerChannel.<init>, io.netty.channel.kqueue.KQueueServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueServerDomainSocketChannel(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.kqueue.KQueueServerDomainSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueServerDomainSocketChannel(io.netty.channel.kqueue.BsdSocket arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.<init>, io.netty.channel.kqueue.KQueueServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.Channel newChildChannel(int arg0, byte[] arg1, int arg2, int arg3) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.kqueue.KQueueDomainSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.unix.DomainSocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.bind, io.netty.channel.kqueue.KQueueServerChannelConfig.getBacklog, io.netty.channel.kqueue.BsdSocket.listen
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.socket, io.netty.channel.kqueue.KQueueServerDomainSocketChannel.config, io.netty.channel.kqueue.KQueueServerDomainSocketChannel.local, io.netty.channel.kqueue.KQueueServerDomainSocketChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 62
        // Строковые константы: "Failed to delete a domain sock...", "Failed to delete a domain sock..."
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.doClose, io.netty.channel.unix.DomainSocketAddress.path, java.io.File.<init>, java.io.File.delete, io.netty.util.internal.logging.InternalLogger.isDebugEnabled и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.local, io.netty.channel.kqueue.KQueueServerDomainSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.unix.DomainSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.localAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerDomainSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
