package io.netty.channel.sctp.oio;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/oio/OioSctpServerChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OioSctpServerChannel extends io.netty.channel.oio.AbstractOioMessageChannel implements io.netty.channel.sctp.SctpServerChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private final com.sun.nio.sctp.SctpServerChannel sch;
    private final io.netty.channel.sctp.SctpServerChannelConfig config;
    private final java.nio.channels.Selector selector;

    // ========== МЕТОДЫ ==========

    private static com.sun.nio.sctp.SctpServerChannel newServerSocket() {
        // Байткод инструкций: 12
        // Строковые константы: "failed to create a sctp server..."
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.open, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public OioSctpServerChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.newServerSocket, io.netty.channel.sctp.oio.OioSctpServerChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioSctpServerChannel(com.sun.nio.sctp.SctpServerChannel arg0) {
        // Байткод инструкций: 85
        // Строковые константы: "sctp server channel", "Failed to close a sctp server ...", "failed to initialize a sctp se..." и еще 1
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.<init>, java.lang.NullPointerException.<init>, com.sun.nio.sctp.SctpServerChannel.configureBlocking, java.nio.channels.Selector.open, com.sun.nio.sctp.SctpServerChannel.register и другие...
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch, io.netty.channel.sctp.oio.OioSctpServerChannel.selector, io.netty.channel.sctp.oio.OioSctpServerChannel.config, io.netty.channel.sctp.oio.OioSctpServerChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.isOpen
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.getAllLocalAddresses, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allLocalAddresses() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.getAllLocalAddresses, java.util.Set.size, java.util.LinkedHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.isOpen, io.netty.channel.sctp.oio.OioSctpServerChannel.localAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.sctp.SctpServerChannelConfig.getBacklog, com.sun.nio.sctp.SctpServerChannel.bind
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch, io.netty.channel.sctp.oio.OioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 17
        // Строковые константы: "Failed to close a selector."
        // Вызовы методов: java.nio.channels.Selector.close, io.netty.util.internal.logging.InternalLogger.warn, com.sun.nio.sctp.SctpServerChannel.close
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.selector, io.netty.channel.sctp.oio.OioSctpServerChannel.logger, io.netty.channel.sctp.oio.OioSctpServerChannel.sch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 81
        // Строковые константы: "Failed to create a new channel...", "Failed to close a sctp channel..."
        // Числовые константы: 1000
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.isActive, java.nio.channels.Selector.select, java.nio.channels.Selector.selectedKeys, java.util.Set.iterator, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.selector, io.netty.channel.sctp.oio.OioSctpServerChannel.sch, io.netty.channel.sctp.oio.OioSctpServerChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.newPromise, io.netty.channel.sctp.oio.OioSctpServerChannel.bindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, com.sun.nio.sctp.SctpServerChannel.bindAddress, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.newPromise, io.netty.channel.sctp.oio.OioSctpServerChannel.unbindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, com.sun.nio.sctp.SctpServerChannel.unbindAddress, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpServerChannel.sch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.channel.sctp.oio.OioSctpServerChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpServerChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
