package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/DefaultDatagramChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultDatagramChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.socket.DatagramChannelConfig {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.net.DatagramSocket javaSocket;
    private volatile boolean activeOnOpen;

    // ========== МЕТОДЫ ==========

    public DefaultDatagramChannelConfig(io.netty.channel.socket.DatagramChannel arg0, java.net.DatagramSocket arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "javaSocket"
        // Вызовы методов: io.netty.channel.FixedRecvByteBufAllocator.<init>, io.netty.channel.DefaultChannelConfig.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.net.DatagramSocket javaSocket() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.socket.DefaultDatagramChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.ChannelOption.SO_BROADCAST, io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.IP_MULTICAST_LOOP_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.isBroadcast, java.lang.Boolean.valueOf, io.netty.channel.socket.DefaultDatagramChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.socket.DefaultDatagramChannelConfig.getSendBufferSize и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_BROADCAST, io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.IP_MULTICAST_LOOP_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.validate, java.lang.Boolean.booleanValue, io.netty.channel.socket.DefaultDatagramChannelConfig.setBroadcast, java.lang.Integer.intValue, io.netty.channel.socket.DefaultDatagramChannelConfig.setReceiveBufferSize и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_BROADCAST, io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.IP_MULTICAST_LOOP_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setActiveOnOpen(boolean arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Can only changed before channe..."
        // Вызовы методов: io.netty.channel.Channel.isRegistered, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.channel, io.netty.channel.socket.DefaultDatagramChannelConfig.activeOnOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBroadcast() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.DatagramSocket.getBroadcast, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.DatagramChannelConfig setBroadcast(boolean arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "A non-root user can't receive ..."
        // Вызовы методов: java.net.DatagramSocket.getLocalAddress, java.net.InetAddress.isAnyLocalAddress, io.netty.util.internal.PlatformDependent.isWindows, io.netty.util.internal.PlatformDependent.maybeSuperUser, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket, io.netty.channel.socket.DefaultDatagramChannelConfig.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetAddress getInterface() {
        // Байткод инструкций: 23
        // Вызовы методов: java.net.MulticastSocket.getInterface, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setInterface(java.net.InetAddress arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.MulticastSocket.setInterface, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLoopbackModeDisabled() {
        // Байткод инструкций: 23
        // Вызовы методов: java.net.MulticastSocket.getLoopbackMode, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.DatagramChannelConfig setLoopbackModeDisabled(boolean arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.MulticastSocket.setLoopbackMode, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.NetworkInterface getNetworkInterface() {
        // Байткод инструкций: 23
        // Вызовы методов: java.net.MulticastSocket.getNetworkInterface, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setNetworkInterface(java.net.NetworkInterface arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.MulticastSocket.setNetworkInterface, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReuseAddress() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.DatagramSocket.getReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.DatagramChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.DatagramSocket.setReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.DatagramSocket.getReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.DatagramChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.DatagramSocket.setReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSendBufferSize() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.DatagramSocket.getSendBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.DatagramChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.DatagramSocket.setSendBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTimeToLive() {
        // Байткод инструкций: 23
        // Вызовы методов: java.net.MulticastSocket.getTimeToLive, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.DatagramChannelConfig setTimeToLive(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.MulticastSocket.setTimeToLive, io.netty.channel.ChannelException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTrafficClass() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.DatagramSocket.getTrafficClass, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.DatagramChannelConfig setTrafficClass(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.DatagramSocket.setTrafficClass, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultDatagramChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
