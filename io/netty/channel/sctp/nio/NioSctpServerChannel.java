package io.netty.channel.sctp.nio;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/nio/NioSctpServerChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NioSctpServerChannel extends io.netty.channel.nio.AbstractNioMessageChannel implements io.netty.channel.sctp.SctpServerChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private final io.netty.channel.sctp.SctpServerChannelConfig config;

    // ========== МЕТОДЫ ==========

    private static com.sun.nio.sctp.SctpServerChannel newSocket() {
        // Байткод инструкций: 12
        // Строковые константы: "Failed to open a server socket..."
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.open, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NioSctpServerChannel() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.newSocket, io.netty.channel.nio.AbstractNioMessageChannel.<init>, io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, io.netty.channel.sctp.nio.NioSctpServerChannel$NioSctpServerChannelConfig.<init>
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpServerChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allLocalAddresses() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, com.sun.nio.sctp.SctpServerChannel.getAllLocalAddresses, java.util.Set.size, java.util.LinkedHashSet.<init>, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.isOpen, io.netty.channel.sctp.nio.NioSctpServerChannel.allLocalAddresses, java.util.Set.isEmpty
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

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.nio.sctp.SctpServerChannel javaChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, com.sun.nio.sctp.SctpServerChannel.getAllLocalAddresses, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, io.netty.channel.sctp.SctpServerChannelConfig.getBacklog, com.sun.nio.sctp.SctpServerChannel.bind
        // Доступ к полям: io.netty.channel.sctp.nio.NioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, com.sun.nio.sctp.SctpServerChannel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doReadMessages(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, com.sun.nio.sctp.SctpServerChannel.accept, io.netty.channel.sctp.nio.NioSctpChannel.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.newPromise, io.netty.channel.sctp.nio.NioSctpServerChannel.bindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.eventLoop, io.netty.channel.nio.NioEventLoop.inEventLoop, io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, com.sun.nio.sctp.SctpServerChannel.bindAddress, io.netty.channel.ChannelPromise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.newPromise, io.netty.channel.sctp.nio.NioSctpServerChannel.unbindAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.eventLoop, io.netty.channel.nio.NioEventLoop.inEventLoop, io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel, com.sun.nio.sctp.SctpServerChannel.unbindAddress, io.netty.channel.ChannelPromise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.channel.sctp.nio.NioSctpServerChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.nio.NioSctpServerChannel.clearReadPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
