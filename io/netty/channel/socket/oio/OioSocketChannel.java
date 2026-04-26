package io.netty.channel.socket.oio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/oio/OioSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OioSocketChannel extends io.netty.channel.oio.OioByteStreamChannel implements io.netty.channel.socket.SocketChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.net.Socket socket;
    private final io.netty.channel.socket.oio.OioSocketChannelConfig config;

    // ========== МЕТОДЫ ==========

    public OioSocketChannel() {
        // Байткод инструкций: 6
        // Вызовы методов: java.net.Socket.<init>, io.netty.channel.socket.oio.OioSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioSocketChannel(java.net.Socket arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioSocketChannel(io.netty.channel.Channel arg0, java.net.Socket arg1) {
        // Байткод инструкций: 75
        // Строковые константы: "Failed to close a socket.", "failed to initialize a socket", "Failed to close a socket."
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.<init>, io.netty.channel.socket.oio.DefaultOioSocketChannelConfig.<init>, java.net.Socket.isConnected, java.net.Socket.getInputStream, java.net.Socket.getOutputStream и другие...
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket, io.netty.channel.socket.oio.OioSocketChannel.config, io.netty.channel.socket.oio.OioSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.socket.ServerSocketChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.oio.OioSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.isClosed
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.Socket.isClosed, java.net.Socket.isConnected
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOutputShutdown() {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.Socket.isOutputShutdown, io.netty.channel.socket.oio.OioSocketChannel.isActive
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInputShutdown() {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.Socket.isInputShutdown, io.netty.channel.socket.oio.OioSocketChannel.isActive
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 19
        // Вызовы методов: java.net.Socket.isInputShutdown, java.net.Socket.isOutputShutdown, io.netty.channel.socket.oio.OioSocketChannel.isActive
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void doShutdownOutput() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownOutput0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture shutdownOutput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.newPromise, io.netty.channel.socket.oio.OioSocketChannel.shutdownOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownInput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.newPromise, io.netty.channel.socket.oio.OioSocketChannel.shutdownInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdown() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.newPromise, io.netty.channel.socket.oio.OioSocketChannel.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: java.net.Socket.isClosed, io.netty.channel.oio.OioByteStreamChannel.doReadBytes
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelFuture shutdownOutput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.socket.oio.OioSocketChannel.shutdownOutput0, io.netty.channel.socket.oio.OioSocketChannel$1.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownOutput0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownOutput0, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownOutput0() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.shutdownOutput
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture shutdownInput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.socket.oio.OioSocketChannel.shutdownInput0, io.netty.channel.socket.oio.OioSocketChannel$2.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownInput0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.shutdownInput, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture shutdown(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownOutput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.socket.oio.OioSocketChannel.shutdownOutputDone, io.netty.channel.socket.oio.OioSocketChannel$3.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownOutputDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownInput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.socket.oio.OioSocketChannel.shutdownDone, io.netty.channel.socket.oio.OioSocketChannel$4.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void shutdownDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Exception suppressed because a..."
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.getLocalSocketAddress
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.getRemoteSocketAddress
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.SocketUtils.bind
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 65
        // Строковые константы: "connection timed out: "
        // Вызовы методов: io.netty.util.internal.SocketUtils.bind, io.netty.channel.socket.oio.OioSocketChannel.config, io.netty.channel.socket.oio.OioSocketChannelConfig.getConnectTimeoutMillis, io.netty.util.internal.SocketUtils.connect, java.net.Socket.getInputStream и другие...
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.close
        // Доступ к полям: io.netty.channel.socket.oio.OioSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean checkInputShutdown() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.isInputShutdown, io.netty.channel.socket.oio.OioSocketChannel.config, io.netty.channel.socket.oio.OioSocketChannelConfig.getSoTimeout, java.lang.Thread.sleep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setReadPending(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.setReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void clearReadPending0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.socket.oio.OioSocketChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownOutput0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.socket.oio.OioSocketChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownInput0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.socket.oio.OioSocketChannel arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownOutputDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.oio.OioSocketChannel.shutdownDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
