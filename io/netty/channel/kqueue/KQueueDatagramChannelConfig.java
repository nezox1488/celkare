package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueDatagramChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueDatagramChannelConfig extends io.netty.channel.kqueue.KQueueChannelConfig implements io.netty.channel.socket.DatagramChannelConfig {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.RecvByteBufAllocator DEFAULT_RCVBUF_ALLOCATOR;
    private final io.netty.channel.kqueue.KQueueDatagramChannel datagramChannel;
    private boolean activeOnOpen;

    // ========== МЕТОДЫ ==========

    KQueueDatagramChannelConfig(io.netty.channel.kqueue.KQueueDatagramChannel arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.<init>, io.netty.channel.kqueue.KQueueDatagramChannelConfig.setRecvByteBufAllocator
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannelConfig.DEFAULT_RCVBUF_ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.getOptions, io.netty.channel.kqueue.KQueueDatagramChannelConfig.getOptions и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_BROADCAST, io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.IP_MULTICAST_LOOP_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.isBroadcast, java.lang.Boolean.valueOf, io.netty.channel.kqueue.KQueueDatagramChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.kqueue.KQueueDatagramChannelConfig.getSendBufferSize и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_BROADCAST, io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.IP_MULTICAST_LOOP_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 130
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.validate, java.lang.Boolean.booleanValue, io.netty.channel.kqueue.KQueueDatagramChannelConfig.setBroadcast, java.lang.Integer.intValue, io.netty.channel.kqueue.KQueueDatagramChannelConfig.setReceiveBufferSize и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_BROADCAST, io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.IP_MULTICAST_LOOP_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setActiveOnOpen(boolean arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Can only changed before channe..."
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.isRegistered, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.channel, io.netty.channel.kqueue.KQueueDatagramChannelConfig.activeOnOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean getActiveOnOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.activeOnOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReusePort() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isReusePort, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setReusePort(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setReusePort, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setRcvAllocTransportProvidesGuess(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setRcvAllocTransportProvidesGuess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSendBufferSize() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.getSendBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setSendBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.getReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTrafficClass() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.getTrafficClass, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setTrafficClass(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setTrafficClass, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReuseAddress() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBroadcast() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isBroadcast, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setBroadcast(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setBroadcast, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDatagramChannelConfig.datagramChannel, io.netty.channel.kqueue.KQueueDatagramChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLoopbackModeDisabled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.DatagramChannelConfig setLoopbackModeDisabled(boolean arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Multicast not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTimeToLive() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setTimeToLive(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Multicast not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetAddress getInterface() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setInterface(java.net.InetAddress arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Multicast not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.NetworkInterface getNetworkInterface() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueDatagramChannelConfig setNetworkInterface(java.net.NetworkInterface arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Multicast not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setRcvAllocTransportProvidesGuess(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setRcvAllocTransportProvidesGuess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setNetworkInterface(java.net.NetworkInterface arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setNetworkInterface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setInterface(java.net.InetAddress arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setInterface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setTimeToLive(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setTimeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setBroadcast(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setBroadcast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setReuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setTrafficClass(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setTrafficClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDatagramChannelConfig.setSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
