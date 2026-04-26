package io.netty.channel.sctp.nio;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/nio/NioSctpChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioSctpChannel extends io.netty.channel.nio.AbstractNioMessageChannel implements io.netty.channel.sctp.SctpChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.channel.sctp.SctpChannelConfig config;
    private final com.sun.nio.sctp.NotificationHandler notificationHandler;

    // ========== МЕТОДЫ ==========

    private static com.sun.nio.sctp.SctpChannel newSctpChannel() {
        // Байткод инструкций: 12
        // Строковые константы: "Failed to open a sctp channel."
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.open, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NioSctpChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.newSctpChannel, io.netty.channel.sctp.nio.NioSctpChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioSctpChannel(com.sun.nio.sctp.SctpChannel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioSctpChannel(io.netty.channel.Channel arg0, com.sun.nio.sctp.SctpChannel arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "Failed to close a partially in...", "Failed to enter non-blocking m..."
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.<init>, com.sun.nio.sctp.SctpChannel.configureBlocking, io.netty.channel.sctp.nio.NioSctpChannel$NioSctpChannelConfig.<init>, io.netty.channel.sctp.SctpNotificationHandler.<init>, com.sun.nio.sctp.SctpChannel.close и другие...
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpChannel.config, io.netty.channel.sctp.nio.NioSctpChannel.notificationHandler, io.netty.channel.sctp.nio.NioSctpChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.Association association() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.association
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allLocalAddresses() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.getAllLocalAddresses, java.util.Set.size, java.util.LinkedHashSet.<init>, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allRemoteAddresses() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.getRemoteAddresses, java.util.Set.size, java.util.HashSet.<init>, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.nio.sctp.SctpChannel javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.isOpen, io.netty.channel.sctp.nio.NioSctpChannel.association
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.getAllLocalAddresses, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.getRemoteAddresses, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.bind, com.sun.nio.sctp.SctpChannel.connect, io.netty.channel.sctp.nio.NioSctpChannel.selectionKey, java.nio.channels.SelectionKey.interestOps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.finishConnect, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 106
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, io.netty.channel.sctp.nio.NioSctpChannel.unsafe, io.netty.channel.nio.AbstractNioChannel$NioUnsafe.recvBufAllocHandle, io.netty.channel.sctp.nio.NioSctpChannel.config, io.netty.channel.sctp.SctpChannelConfig.getAllocator и другие...
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpChannel.notificationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean doWriteMessage(java.lang.Object arg0, io.netty.channel.ChannelOutboundBuffer arg1) throws java.lang.Exception {
        // Байткод инструкций: 86
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.sctp.nio.NioSctpChannel.alloc, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.isDirect и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 52
        // Строковые константы: "unsupported message type: ", " (expected: "
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.content, io.netty.buffer.ByteBuf.isDirect, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.streamIdentifier и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.newPromise, io.netty.channel.sctp.nio.NioSctpChannel.bindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.eventLoop, io.netty.channel.nio.NioEventLoop.inEventLoop, io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.bindAddress, io.netty.channel.ChannelPromise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.newPromise, io.netty.channel.sctp.nio.NioSctpChannel.unbindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.eventLoop, io.netty.channel.nio.NioEventLoop.inEventLoop, io.netty.channel.sctp.nio.NioSctpChannel.javaChannel, com.sun.nio.sctp.SctpChannel.unbindAddress, io.netty.channel.ChannelPromise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.channel.sctp.nio.NioSctpChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
