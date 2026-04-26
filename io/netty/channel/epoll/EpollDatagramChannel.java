package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollDatagramChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class EpollDatagramChannel extends io.netty.channel.epoll.AbstractEpollChannel implements io.netty.channel.socket.DatagramChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;
    private final io.netty.channel.epoll.EpollDatagramChannelConfig config;
    private volatile boolean connected;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public EpollDatagramChannel() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketDgram, io.netty.channel.epoll.AbstractEpollChannel.<init>, io.netty.channel.epoll.EpollDatagramChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLIN, io.netty.channel.epoll.EpollDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollDatagramChannel(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.EpollDatagramChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollDatagramChannel(io.netty.channel.epoll.LinuxSocket arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.<init>, io.netty.channel.epoll.EpollDatagramChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLIN, io.netty.channel.epoll.EpollDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isOpen, io.netty.channel.epoll.EpollDatagramChannelConfig.getActiveOnOpen, io.netty.channel.epoll.EpollDatagramChannel.isRegistered
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.socket, io.netty.channel.epoll.EpollDatagramChannel.config, io.netty.channel.epoll.EpollDatagramChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isConnected() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.epoll.EpollDatagramChannel.joinGroup, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.epoll.EpollDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 25
        // Строковые константы: "multicastAddress", "networkInterface", "Multicast not supported"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.epoll.EpollDatagramChannel.leaveGroup, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.epoll.EpollDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 25
        // Строковые константы: "multicastAddress", "networkInterface", "Multicast not supported"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "multicastAddress", "sourceToBlock", "networkInterface" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newPromise, io.netty.channel.epoll.EpollDatagramChannel.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.epoll.EpollDatagramChannel.block, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel$EpollDatagramChannelUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.doBind
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 118
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.epoll.EpollDatagramChannel.clearFlag, io.netty.channel.ChannelOutboundBuffer.size, io.netty.channel.epoll.NativeDatagramPacketArray.getInstance, io.netty.channel.epoll.NativeDatagramPacketArray.count и другие...
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLOUT, io.netty.channel.epoll.Native.IS_SUPPORTING_SENDMMSG, io.netty.channel.epoll.EpollDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doWriteMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 166
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, io.netty.channel.AddressedEnvelope.recipient, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.memoryAddress и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.socket, io.netty.channel.epoll.EpollDatagramChannel.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 103
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.channel.unix.UnixChannelUtil.isBufferCopyNeededForWrite, io.netty.channel.epoll.EpollDatagramChannel.newDirectBuffer, io.netty.channel.socket.DatagramPacket.recipient, io.netty.channel.socket.DatagramPacket.<init> и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollDatagramChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.disconnect
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.socket, io.netty.channel.epoll.EpollDatagramChannel.active, io.netty.channel.epoll.EpollDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.doConnect
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.doClose
        // Доступ к полям: io.netty.channel.epoll.EpollDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.epoll.EpollChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
