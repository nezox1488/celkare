package io.netty.channel.socket.nio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/nio/NioSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioSocketChannel extends io.netty.channel.nio.AbstractNioByteChannel implements io.netty.channel.socket.SocketChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.nio.channels.spi.SelectorProvider DEFAULT_SELECTOR_PROVIDER;
    private final io.netty.channel.socket.SocketChannelConfig config;

    // ========== МЕТОДЫ ==========

    private static java.nio.channels.SocketChannel newSocket(java.nio.channels.spi.SelectorProvider arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Failed to open a socket."
        // Вызовы методов: java.nio.channels.spi.SelectorProvider.openSocketChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NioSocketChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel.DEFAULT_SELECTOR_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioSocketChannel(java.nio.channels.spi.SelectorProvider arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.newSocket, io.netty.channel.socket.nio.NioSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioSocketChannel(java.nio.channels.SocketChannel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioSocketChannel(io.netty.channel.Channel arg0, java.nio.channels.SocketChannel arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.<init>, java.nio.channels.SocketChannel.socket, io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.socket.ServerSocketChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.SocketChannel javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.isOpen, java.nio.channels.SocketChannel.isConnected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOutputShutdown() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.socket, java.net.Socket.isOutputShutdown, io.netty.channel.socket.nio.NioSocketChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInputShutdown() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.socket, java.net.Socket.isInputShutdown, io.netty.channel.socket.nio.NioSocketChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.socket, java.net.Socket.isInputShutdown, java.net.Socket.isOutputShutdown, io.netty.channel.socket.nio.NioSocketChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void doShutdownOutput() throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.shutdownOutput, java.nio.channels.SocketChannel.socket, java.net.Socket.shutdownOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture shutdownOutput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.newPromise, io.netty.channel.socket.nio.NioSocketChannel.shutdownOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownOutput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.socket.nio.NioSocketChannel.unsafe, io.netty.channel.AbstractChannel$AbstractUnsafe.shutdownOutput, io.netty.channel.socket.nio.NioSocketChannel$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownInput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.newPromise, io.netty.channel.socket.nio.NioSocketChannel.shutdownInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isInputShutdown0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.isInputShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture shutdownInput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.socket.nio.NioSocketChannel.shutdownInput0, io.netty.channel.socket.nio.NioSocketChannel$2.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdown() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.newPromise, io.netty.channel.socket.nio.NioSocketChannel.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdown(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.shutdownOutput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.socket.nio.NioSocketChannel.shutdownOutputDone, io.netty.channel.socket.nio.NioSocketChannel$3.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownOutputDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.shutdownInput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.socket.nio.NioSocketChannel.shutdownDone, io.netty.channel.socket.nio.NioSocketChannel$4.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void shutdownDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Exception suppressed because a..."
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownInput0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.shutdownInput0, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownInput0() throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.shutdownInput, java.nio.channels.SocketChannel.socket, java.net.Socket.shutdownInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.socket, java.net.Socket.getLocalSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.socket, java.net.Socket.getRemoteSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.doBind0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doBind0(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, io.netty.util.internal.SocketUtils.bind, java.nio.channels.SocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.doBind0, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, io.netty.util.internal.SocketUtils.connect, io.netty.channel.socket.nio.NioSocketChannel.selectionKey, java.nio.channels.SelectionKey.interestOps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.finishConnect, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.doClose, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, java.nio.channels.SocketChannel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.unsafe, io.netty.channel.nio.AbstractNioChannel$NioUnsafe.recvBufAllocHandle, io.netty.buffer.ByteBuf.writableBytes, io.netty.channel.RecvByteBufAllocator$Handle.attemptedBytesRead, io.netty.channel.socket.nio.NioSocketChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int doWriteBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, io.netty.buffer.ByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long doWriteFileRegion(io.netty.channel.FileRegion arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.FileRegion.transferred, io.netty.channel.socket.nio.NioSocketChannel.javaChannel, io.netty.channel.FileRegion.transferTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void adjustMaxBytesPerGatheringWrite(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.setMaxBytesPerGatheringWrite
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 113
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel, io.netty.channel.socket.nio.NioSocketChannel.config, io.netty.channel.socket.SocketChannelConfig.getWriteSpinCount, io.netty.channel.ChannelOutboundBuffer.isEmpty, io.netty.channel.socket.nio.NioSocketChannel.clearOpWrite и другие...
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.channel.socket.nio.NioSocketChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.shutdownInput0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.socket.nio.NioSocketChannel arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.shutdownOutputDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.shutdownDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(io.netty.channel.socket.nio.NioSocketChannel arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.doDeregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$600(io.netty.channel.socket.nio.NioSocketChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
