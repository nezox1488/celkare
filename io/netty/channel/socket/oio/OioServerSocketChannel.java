package io.netty.channel.socket.oio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/oio/OioServerSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OioServerSocketChannel extends io.netty.channel.oio.AbstractOioMessageChannel implements io.netty.channel.socket.ServerSocketChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    final java.net.ServerSocket socket;
    final java.util.concurrent.locks.Lock shutdownLock;
    private final io.netty.channel.socket.oio.OioServerSocketChannelConfig config;

    // ========== МЕТОДЫ ==========

    private static java.net.ServerSocket newServerSocket() {
        // Байткод инструкций: 14
        // Строковые константы: "failed to create a server sock..."
        // Вызовы методов: java.net.ServerSocket.<init>, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public OioServerSocketChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannel.newServerSocket, io.netty.channel.socket.oio.OioServerSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioServerSocketChannel(java.net.ServerSocket arg0) {
        // Байткод инструкций: 85
        // Строковые константы: "socket", "Failed to close a partially in...", "Failed to set the server socke..." и еще 1
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.<init>, java.util.concurrent.locks.ReentrantLock.<init>, java.lang.NullPointerException.<init>, java.net.ServerSocket.setSoTimeout, java.net.ServerSocket.close и другие...
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.shutdownLock, io.netty.channel.socket.oio.OioServerSocketChannel.logger, io.netty.channel.socket.oio.OioServerSocketChannel.socket, io.netty.channel.socket.oio.OioServerSocketChannel.config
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

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.oio.OioServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.config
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

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.ServerSocket.isClosed
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannel.isOpen, java.net.ServerSocket.isBound
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.SocketUtils.localSocketAddress
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannelConfig.getBacklog, java.net.ServerSocket.bind
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.socket, io.netty.channel.socket.oio.OioServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.ServerSocket.close
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Строковые константы: "Failed to create a new channel...", "Failed to close a socket."
        // Вызовы методов: java.net.ServerSocket.isClosed, java.net.ServerSocket.accept, io.netty.channel.socket.oio.OioSocketChannel.<init>, java.util.List.add, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.socket.oio.OioServerSocketChannel.socket, io.netty.channel.socket.oio.OioServerSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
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

    protected void setReadPending(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.setReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void clearReadPending0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
