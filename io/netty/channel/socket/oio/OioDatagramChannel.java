package io.netty.channel.socket.oio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/oio/OioDatagramChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OioDatagramChannel extends io.netty.channel.oio.AbstractOioMessageChannel implements io.netty.channel.socket.DatagramChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;
    private final java.net.MulticastSocket socket;
    private final io.netty.channel.socket.oio.OioDatagramChannelConfig config;
    private final java.net.DatagramPacket tmpPacket;

    // ========== МЕТОДЫ ==========

    private static java.net.MulticastSocket newSocket() {
        // Байткод инструкций: 15
        // Строковые константы: "failed to create a new socket"
        // Вызовы методов: java.net.MulticastSocket.<init>, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public OioDatagramChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.newSocket, io.netty.channel.socket.oio.OioDatagramChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OioDatagramChannel(java.net.MulticastSocket arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "Failed to configure the datagr..."
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.<init>, java.net.DatagramPacket.<init>, java.net.MulticastSocket.setSoTimeout, java.net.MulticastSocket.setBroadcast, java.net.MulticastSocket.close и другие...
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_BYTES, io.netty.channel.socket.oio.OioDatagramChannel.tmpPacket, io.netty.channel.socket.oio.OioDatagramChannel.socket, io.netty.channel.socket.oio.OioDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.MulticastSocket.isClosed
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.isOpen, io.netty.channel.socket.oio.OioDatagramChannelConfig.getOption, java.lang.Boolean.booleanValue, io.netty.channel.socket.oio.OioDatagramChannel.isRegistered, java.net.MulticastSocket.isBound
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.config, io.netty.channel.ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION, io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isConnected() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.MulticastSocket.isConnected
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.MulticastSocket.getLocalSocketAddress
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.MulticastSocket.getRemoteSocketAddress
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: java.net.MulticastSocket.bind
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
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

    protected void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 54
        // Строковые константы: "Failed to close a socket.", "Failed to close a socket."
        // Вызовы методов: java.net.MulticastSocket.bind, java.net.MulticastSocket.connect, java.net.MulticastSocket.close, io.netty.util.internal.logging.InternalLogger.warn и другие...
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket, io.netty.channel.socket.oio.OioDatagramChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.MulticastSocket.disconnect
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.MulticastSocket.close
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 132
        // Строковые константы: "socket closed"
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.config, io.netty.channel.socket.oio.OioDatagramChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle, io.netty.channel.socket.DatagramChannelConfig.getAllocator, io.netty.channel.RecvByteBufAllocator$Handle.guess и другие...
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.tmpPacket, io.netty.channel.socket.oio.OioDatagramChannel.socket, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 104
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.AddressedEnvelope.recipient, io.netty.channel.AddressedEnvelope.content, io.netty.buffer.ByteBuf.readableBytes, java.net.DatagramPacket.setSocketAddress и другие...
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.tmpPacket, io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.newPromise, io.netty.channel.socket.oio.OioDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.ensureBound, java.net.MulticastSocket.joinGroup, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.newPromise, io.netty.channel.socket.oio.OioDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.ensureBound, java.net.MulticastSocket.joinGroup, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.socket.oio.OioDatagramChannel.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void ensureBound() {
        // Байткод инструкций: 18
        // Строковые константы: " must be bound to join a group..."
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.isActive, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.newPromise, io.netty.channel.socket.oio.OioDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.net.MulticastSocket.leaveGroup, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.newPromise, io.netty.channel.socket.oio.OioDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.net.MulticastSocket.leaveGroup, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.socket.oio.OioDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.socket.oio.OioDatagramChannel.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.socket.oio.OioDatagramChannel.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.socket.oio.OioDatagramChannel.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.oio.OioDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
