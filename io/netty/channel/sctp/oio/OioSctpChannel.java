package io.netty.channel.sctp.oio;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/oio/OioSctpChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OioSctpChannel extends io.netty.channel.oio.AbstractOioMessageChannel implements io.netty.channel.sctp.SctpChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPE;
    private final com.sun.nio.sctp.SctpChannel field129;
    private final io.netty.channel.sctp.SctpChannelConfig config;
    private final java.nio.channels.Selector readSelector;
    private final java.nio.channels.Selector writeSelector;
    private final java.nio.channels.Selector connectSelector;
    private final com.sun.nio.sctp.NotificationHandler notificationHandler;

    // ========== МЕТОДЫ ==========

    private static com.sun.nio.sctp.SctpChannel openChannel() {
        // Байткод инструкций: 12
        // Строковые константы: "Failed to open a sctp channel."
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.open, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public OioSctpChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.openChannel, io.netty.channel.sctp.oio.OioSctpChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioSctpChannel(com.sun.nio.sctp.SctpChannel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioSctpChannel(io.netty.channel.Channel arg0, com.sun.nio.sctp.SctpChannel arg1) {
        // Байткод инструкций: 101
        // Строковые константы: "Failed to close a sctp channel...", "failed to initialize a sctp ch...", "Failed to close a sctp channel..."
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.<init>, com.sun.nio.sctp.SctpChannel.configureBlocking, java.nio.channels.Selector.open, com.sun.nio.sctp.SctpChannel.register, io.netty.channel.sctp.oio.OioSctpChannel$OioSctpChannelConfig.<init> и другие...
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch, io.netty.channel.sctp.oio.OioSctpChannel.readSelector, io.netty.channel.sctp.oio.OioSctpChannel.writeSelector, io.netty.channel.sctp.oio.OioSctpChannel.connectSelector, io.netty.channel.sctp.oio.OioSctpChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.isOpen
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 129
        // Числовые константы: 1000
        // Вызовы методов: java.nio.channels.Selector.isOpen, java.nio.channels.Selector.select, java.nio.channels.Selector.selectedKeys, java.util.Set.clear, io.netty.channel.sctp.oio.OioSctpChannel.unsafe и другие...
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.readSelector, io.netty.channel.sctp.oio.OioSctpChannel.ch, io.netty.channel.sctp.oio.OioSctpChannel.notificationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 117
        // Числовые константы: 1000
        // Вызовы методов: java.nio.channels.Selector.isOpen, io.netty.channel.ChannelOutboundBuffer.size, java.nio.channels.Selector.select, java.nio.channels.Selector.selectedKeys, java.util.Set.isEmpty и другие...
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.writeSelector, io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.EXPECTED_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.Association association() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.association
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.isOpen, io.netty.channel.sctp.oio.OioSctpChannel.association
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getAllLocalAddresses, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allLocalAddresses() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getAllLocalAddresses, java.util.Set.size, java.util.LinkedHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getRemoteAddresses, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allRemoteAddresses() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getRemoteAddresses, java.util.Set.size, java.util.LinkedHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.bind
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 78
        // Числовые константы: 1000
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.bind, com.sun.nio.sctp.SctpChannel.connect, java.nio.channels.Selector.select, java.nio.channels.Selector.selectedKeys, java.util.Set.iterator и другие...
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch, io.netty.channel.sctp.oio.OioSctpChannel.connectSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 16
        // Строковые константы: "read", "write", "connect"
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.closeSelector, com.sun.nio.sctp.SctpChannel.close
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.readSelector, io.netty.channel.sctp.oio.OioSctpChannel.writeSelector, io.netty.channel.sctp.oio.OioSctpChannel.connectSelector, io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void closeSelector(java.lang.String arg0, java.nio.channels.Selector arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "Failed to close a ", " selector."
        // Вызовы методов: java.nio.channels.Selector.close, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.newPromise, io.netty.channel.sctp.oio.OioSctpChannel.bindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, com.sun.nio.sctp.SctpChannel.bindAddress, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.newPromise, io.netty.channel.sctp.oio.OioSctpChannel.unbindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, com.sun.nio.sctp.SctpChannel.unbindAddress, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.sctp.oio.OioSctpChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.channel.sctp.oio.OioSctpChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.oio.OioSctpChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
