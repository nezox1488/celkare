package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueDatagramChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueDatagramChannel extends io.netty.channel.kqueue.AbstractKQueueChannel implements io.netty.channel.socket.DatagramChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;
    private volatile boolean connected;
    private final io.netty.channel.kqueue.KQueueDatagramChannelConfig config;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public KQueueDatagramChannel() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketDgram, io.netty.channel.kqueue.AbstractKQueueChannel.<init>, io.netty.channel.kqueue.KQueueDatagramChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueDatagramChannel(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.kqueue.KQueueDatagramChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueDatagramChannel(io.netty.channel.kqueue.BsdSocket arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.<init>, io.netty.channel.kqueue.KQueueDatagramChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isOpen, io.netty.channel.kqueue.KQueueDatagramChannelConfig.getActiveOnOpen, io.netty.channel.kqueue.KQueueDatagramChannel.isRegistered
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.socket, io.netty.channel.kqueue.KQueueDatagramChannel.config, io.netty.channel.kqueue.KQueueDatagramChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isConnected() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.kqueue.KQueueDatagramChannel.joinGroup, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.kqueue.KQueueDatagramChannel.joinGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.joinGroup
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
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.kqueue.KQueueDatagramChannel.leaveGroup, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.kqueue.KQueueDatagramChannel.leaveGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.leaveGroup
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
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.block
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
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newPromise, io.netty.channel.kqueue.KQueueDatagramChannel.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.localAddress, java.net.InetSocketAddress.getAddress, java.net.NetworkInterface.getByInetAddress, io.netty.channel.kqueue.KQueueDatagramChannel.block, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe newUnsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel$KQueueDatagramChannelUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.doBind
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.kqueue.KQueueDatagramChannel.writeFilter, io.netty.channel.kqueue.KQueueDatagramChannel.config, io.netty.channel.kqueue.KQueueDatagramChannelConfig.getWriteSpinCount, io.netty.channel.kqueue.KQueueDatagramChannel.doWriteMessage и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doWriteMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 166
        // Вызовы методов: io.netty.channel.AddressedEnvelope.content, io.netty.channel.AddressedEnvelope.recipient, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.memoryAddress и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.socket, io.netty.channel.kqueue.KQueueDatagramChannel.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 103
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.channel.unix.UnixChannelUtil.isBufferCopyNeededForWrite, io.netty.channel.kqueue.KQueueDatagramChannel.newDirectBuffer, io.netty.channel.socket.DatagramPacket.recipient, io.netty.channel.socket.DatagramPacket.<init> и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.disconnect
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.socket, io.netty.channel.kqueue.KQueueDatagramChannel.active, io.netty.channel.kqueue.KQueueDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.doConnect
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.doClose
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannel.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.kqueue.KQueueChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
