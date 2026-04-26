package io.netty.channel.udt.nio;

// Декомпилировано с демаппингом из: io/netty/channel/udt/nio/NioUdtAcceptorChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class NioUdtAcceptorChannel extends io.netty.channel.nio.AbstractNioMessageChannel implements io.netty.channel.udt.UdtServerChannel {

    // ========== ПОЛЯ ==========
    protected static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private final io.netty.channel.udt.UdtServerChannelConfig config;

    // ========== МЕТОДЫ ==========

    protected NioUdtAcceptorChannel(com.barchart.udt.nio.ServerSocketChannelUDT arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Failed to close channel.", "Failed to configure channel."
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.<init>, com.barchart.udt.nio.ServerSocketChannelUDT.configureBlocking, io.netty.channel.udt.DefaultUdtServerChannelConfig.<init>, com.barchart.udt.nio.ServerSocketChannelUDT.close, io.netty.util.internal.logging.InternalLogger.isWarnEnabled
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtAcceptorChannel.config, io.netty.channel.udt.nio.NioUdtAcceptorChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected NioUdtAcceptorChannel(com.barchart.udt.TypeUDT arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtProvider.newAcceptorChannelUDT, io.netty.channel.udt.nio.NioUdtAcceptorChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.udt.UdtServerChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtAcceptorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.javaChannel, com.barchart.udt.nio.ServerSocketChannelUDT.socket, io.netty.channel.udt.UdtServerChannelConfig.getBacklog, com.barchart.udt.nio.NioServerSocketUDT.bind
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtAcceptorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.javaChannel, com.barchart.udt.nio.ServerSocketChannelUDT.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doWriteMessage(java.lang.Object arg0, io.netty.channel.ChannelOutboundBuffer arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.javaChannel, com.barchart.udt.nio.ServerSocketChannelUDT.socket, com.barchart.udt.nio.NioServerSocketUDT.isBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.barchart.udt.nio.ServerSocketChannelUDT javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.javaChannel, com.barchart.udt.nio.ServerSocketChannelUDT.socket, io.netty.util.internal.SocketUtils.localSocketAddress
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtAcceptorChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.javaChannel, io.netty.util.internal.SocketUtils.accept, io.netty.channel.udt.nio.NioUdtAcceptorChannel.newConnectorChannel, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract io.netty.channel.udt.UdtChannel newConnectorChannel(com.barchart.udt.nio.SocketChannelUDT arg0);

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtAcceptorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
