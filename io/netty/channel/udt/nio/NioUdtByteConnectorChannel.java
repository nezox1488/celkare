package io.netty.channel.udt.nio;

// Декомпилировано с демаппингом из: io/netty/channel/udt/nio/NioUdtByteConnectorChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioUdtByteConnectorChannel extends io.netty.channel.nio.AbstractNioByteChannel implements io.netty.channel.udt.UdtChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.channel.udt.UdtChannelConfig config;

    // ========== МЕТОДЫ ==========

    public NioUdtByteConnectorChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.<init>
        // Доступ к полям: com.barchart.udt.TypeUDT.STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioUdtByteConnectorChannel(io.netty.channel.Channel arg0, com.barchart.udt.nio.SocketChannelUDT arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "Failed to close channel.", "Failed to configure channel."
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.<init>, com.barchart.udt.nio.SocketChannelUDT.configureBlocking, com.barchart.udt.nio.SocketChannelUDT.socketUDT, com.barchart.udt.SocketUDT.status, com.barchart.udt.StatusUDT.ordinal и другие...
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtByteConnectorChannel$2.$SwitchMap$com$barchart$udt$StatusUDT, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.config, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioUdtByteConnectorChannel(com.barchart.udt.nio.SocketChannelUDT arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioUdtByteConnectorChannel(com.barchart.udt.TypeUDT arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtProvider.newConnectorChannelUDT, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.udt.UdtChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.privilegedBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 54
        // Вызовы методов: java.net.InetSocketAddress.<init>, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.doBind, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, io.netty.util.internal.SocketUtils.connect, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.selectionKey и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 22
        // Строковые константы: "Provider error: failed to fini..."
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.finishConnect, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.selectionKey, java.nio.channels.SelectionKey.interestOps, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.unsafe, io.netty.channel.nio.AbstractNioChannel$NioUnsafe.recvBufAllocHandle, io.netty.buffer.ByteBuf.writableBytes, io.netty.channel.RecvByteBufAllocator$Handle.attemptedBytesRead, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int doWriteBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, io.netty.buffer.ByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.channel.ChannelFuture shutdownInput() {
        // Байткод инструкций: 7
        // Строковые константы: "shutdownInput"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long doWriteFileRegion(io.netty.channel.FileRegion arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isActive() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.isOpen, com.barchart.udt.nio.SocketChannelUDT.isConnectFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.barchart.udt.nio.SocketChannelUDT javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.socket, com.barchart.udt.nio.NioSocketUDT.getLocalSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, com.barchart.udt.nio.SocketChannelUDT.socket, com.barchart.udt.nio.NioSocketUDT.getRemoteSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    private static void privilegedBind(com.barchart.udt.nio.SocketChannelUDT arg0, java.net.SocketAddress arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel$1.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteConnectorChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
