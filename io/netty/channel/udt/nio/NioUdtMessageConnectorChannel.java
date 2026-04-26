package io.netty.channel.udt.nio;

// Декомпилировано с демаппингом из: io/netty/channel/udt/nio/NioUdtMessageConnectorChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioUdtMessageConnectorChannel extends io.netty.channel.nio.AbstractNioMessageChannel implements io.netty.channel.udt.UdtChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private final io.netty.channel.udt.UdtChannelConfig config;

    // ========== МЕТОДЫ ==========

    public NioUdtMessageConnectorChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.<init>
        // Доступ к полям: com.barchart.udt.TypeUDT.DATAGRAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioUdtMessageConnectorChannel(io.netty.channel.Channel arg0, com.barchart.udt.nio.SocketChannelUDT arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Failed to close channel.", "Failed to configure channel."
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.<init>, com.barchart.udt.nio.SocketChannelUDT.configureBlocking, com.barchart.udt.nio.SocketChannelUDT.socketUDT, com.barchart.udt.SocketUDT.status, com.barchart.udt.StatusUDT.ordinal и другие...
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel$2.$SwitchMap$com$barchart$udt$StatusUDT, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.config, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioUdtMessageConnectorChannel(com.barchart.udt.nio.SocketChannelUDT arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioUdtMessageConnectorChannel(com.barchart.udt.TypeUDT arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtProvider.newConnectorChannelUDT, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.udt.UdtChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.privilegedBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 54
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.doBind, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, io.netty.util.internal.SocketUtils.connect, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.selectionKey и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 22
        // Строковые константы: "Provider error: failed to fini..."
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.finishConnect, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.selectionKey, java.nio.channels.SelectionKey.interestOps, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 45
        // Строковые константы: "Invalid config : increase rece..."
        // Вызовы методов: io.netty.channel.udt.UdtChannelConfig.getReceiveBufferSize, io.netty.channel.udt.UdtChannelConfig.getAllocator, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean doWriteMessage(java.lang.Object arg0, io.netty.channel.ChannelOutboundBuffer arg1) throws java.lang.Exception {
        // Байткод инструкций: 59
        // Строковые константы: "Provider error: failed to writ..."
        // Вызовы методов: io.netty.channel.udt.UdtMessage.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, io.netty.buffer.ByteBuf.nioBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.isOpen, com.barchart.udt.nio.SocketChannelUDT.isConnectFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.barchart.udt.nio.SocketChannelUDT javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.socket, com.barchart.udt.nio.NioSocketUDT.getLocalSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.socket, com.barchart.udt.nio.NioSocketUDT.getRemoteSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    private static void privilegedBind(com.barchart.udt.nio.SocketChannelUDT arg0, java.net.SocketAddress arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel$1.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtMessageConnectorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
