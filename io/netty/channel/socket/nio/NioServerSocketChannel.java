package io.netty.channel.socket.nio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/nio/NioServerSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioServerSocketChannel extends io.netty.channel.nio.AbstractNioMessageChannel implements io.netty.channel.socket.ServerSocketChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.nio.channels.spi.SelectorProvider DEFAULT_SELECTOR_PROVIDER;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.channel.socket.ServerSocketChannelConfig config;

    // ========== МЕТОДЫ ==========

    private static java.nio.channels.ServerSocketChannel newSocket(java.nio.channels.spi.SelectorProvider arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Failed to open a server socket..."
        // Вызовы методов: java.nio.channels.spi.SelectorProvider.openServerSocketChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NioServerSocketChannel() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.newSocket, io.netty.channel.socket.nio.NioServerSocketChannel.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioServerSocketChannel.DEFAULT_SELECTOR_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioServerSocketChannel(java.nio.channels.spi.SelectorProvider arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.newSocket, io.netty.channel.socket.nio.NioServerSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioServerSocketChannel(java.nio.channels.ServerSocketChannel arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.<init>, io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel, java.nio.channels.ServerSocketChannel.socket, io.netty.channel.socket.nio.NioServerSocketChannel$NioServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioServerSocketChannel.config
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

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.socket.nio.NioServerSocketChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.nio.NioServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel, java.nio.channels.ServerSocketChannel.socket, java.net.ServerSocket.isBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.ServerSocketChannel javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel, java.nio.channels.ServerSocketChannel.socket, io.netty.util.internal.SocketUtils.localSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel, io.netty.channel.socket.ServerSocketChannelConfig.getBacklog, java.nio.channels.ServerSocketChannel.bind, java.nio.channels.ServerSocketChannel.socket
        // Доступ к полям: io.netty.channel.socket.nio.NioServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel, java.nio.channels.ServerSocketChannel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Строковые константы: "Failed to create a new channel...", "Failed to close a socket."
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel, io.netty.util.internal.SocketUtils.accept, io.netty.channel.socket.nio.NioSocketChannel.<init>, java.util.List.add, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.socket.nio.NioServerSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doFinishConnect() throws java.lang.Exception {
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

    protected boolean closeOnReadError(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.closeOnReadError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.channel.socket.nio.NioServerSocketChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioServerSocketChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
