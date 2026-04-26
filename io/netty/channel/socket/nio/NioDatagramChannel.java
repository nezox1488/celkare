package io.netty.channel.socket.nio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/nio/NioDatagramChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NioDatagramChannel extends io.netty.channel.nio.AbstractNioMessageChannel implements io.netty.channel.socket.DatagramChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.nio.channels.spi.SelectorProvider DEFAULT_SELECTOR_PROVIDER;
    private static final java.lang.String EXPECTED_TYPES;
    private final io.netty.channel.socket.DatagramChannelConfig config;
    private java.util.Map memberships;

    // ========== МЕТОДЫ ==========

    private static java.nio.channels.DatagramChannel newSocket(java.nio.channels.spi.SelectorProvider arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Failed to open a socket."
        // Вызовы методов: java.nio.channels.spi.SelectorProvider.openDatagramChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.channels.DatagramChannel newSocket(java.nio.channels.spi.SelectorProvider arg0, io.netty.channel.socket.InternetProtocolFamily arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "Failed to open a socket."
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newSocket, io.netty.channel.socket.nio.NioDatagramChannel.checkJavaVersion, io.netty.channel.socket.nio.ProtocolFamilyConverter.convert, java.nio.channels.spi.SelectorProvider.openDatagramChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkJavaVersion() {
        // Байткод инструкций: 10
        // Строковые константы: "Only supported on java 7+."
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioDatagramChannel() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newSocket, io.netty.channel.socket.nio.NioDatagramChannel.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.DEFAULT_SELECTOR_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioDatagramChannel(java.nio.channels.spi.SelectorProvider arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newSocket, io.netty.channel.socket.nio.NioDatagramChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioDatagramChannel(io.netty.channel.socket.InternetProtocolFamily arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newSocket, io.netty.channel.socket.nio.NioDatagramChannel.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.DEFAULT_SELECTOR_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioDatagramChannel(java.nio.channels.spi.SelectorProvider arg0, io.netty.channel.socket.InternetProtocolFamily arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newSocket, io.netty.channel.socket.nio.NioDatagramChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NioDatagramChannel(java.nio.channels.DatagramChannel arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.<init>, io.netty.channel.socket.nio.NioDatagramChannelConfig.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.isOpen, io.netty.channel.socket.DatagramChannelConfig.getOption, java.lang.Boolean.booleanValue, io.netty.channel.socket.nio.NioDatagramChannel.isRegistered
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.config, io.netty.channel.ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isConnected() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.isConnected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.nio.channels.DatagramChannel javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.socket, java.net.DatagramSocket.getLocalSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.socket, java.net.DatagramSocket.getRemoteSocketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.doBind0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doBind0(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, io.netty.util.internal.SocketUtils.bind, java.nio.channels.DatagramChannel.socket, java.net.DatagramSocket.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.doBind0, io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.connect, io.netty.channel.socket.nio.NioDatagramChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 112
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, io.netty.channel.socket.nio.NioDatagramChannel.config, io.netty.channel.socket.nio.NioDatagramChannel.unsafe, io.netty.channel.nio.AbstractNioChannel$NioUnsafe.recvBufAllocHandle, io.netty.channel.socket.DatagramChannelConfig.getAllocator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean doWriteMessage(java.lang.Object arg0, io.netty.channel.ChannelOutboundBuffer arg1) throws java.lang.Exception {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.channel.AddressedEnvelope.recipient, io.netty.channel.AddressedEnvelope.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.readerIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.channel.socket.nio.NioDatagramChannel.isSingleDirectBuffer, io.netty.channel.socket.nio.NioDatagramChannel.newDirectBuffer, io.netty.channel.socket.DatagramPacket.recipient, io.netty.channel.socket.DatagramPacket.<init> и другие...
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isSingleDirectBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.isDirect, io.netty.buffer.ByteBuf.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean continueOnWriteError() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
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

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.socket.nio.NioDatagramChannel.joinGroup, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.socket.nio.NioDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 102
        // Строковые константы: "multicastAddress", "networkInterface"
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.checkJavaVersion, java.lang.NullPointerException.<init>, io.netty.channel.socket.nio.NioDatagramChannel.javaChannel, java.nio.channels.DatagramChannel.join, java.util.HashMap.<init> и другие...
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.memberships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.socket.nio.NioDatagramChannel.leaveGroup, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.socket.nio.NioDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 96
        // Строковые константы: "multicastAddress", "networkInterface"
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.checkJavaVersion, java.lang.NullPointerException.<init>, java.util.Map.get, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.memberships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 88
        // Строковые константы: "multicastAddress", "sourceToBlock", "networkInterface"
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.checkJavaVersion, java.lang.NullPointerException.<init>, java.util.Map.get, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannel.memberships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.newPromise, io.netty.channel.socket.nio.NioDatagramChannel.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.socket.nio.NioDatagramChannel.block, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setReadPending(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.setReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearReadPending0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean closeOnReadError(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.closeOnReadError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
