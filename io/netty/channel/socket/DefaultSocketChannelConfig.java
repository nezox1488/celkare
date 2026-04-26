package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/DefaultSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSocketChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.socket.SocketChannelConfig {

    // ========== ПОЛЯ ==========
    protected final java.net.Socket javaSocket;
    private volatile boolean allowHalfClosure;

    // ========== МЕТОДЫ ==========

    public DefaultSocketChannelConfig(io.netty.channel.socket.SocketChannel arg0, java.net.Socket arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "javaSocket"
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, java.lang.NullPointerException.<init>, io.netty.util.internal.PlatformDependent.canEnableTcpNoDelayByDefault, io.netty.channel.socket.DefaultSocketChannelConfig.setTcpNoDelay
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.socket.DefaultSocketChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.TCP_NODELAY, io.netty.channel.ChannelOption.SO_KEEPALIVE, io.netty.channel.ChannelOption.SO_REUSEADDR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.socket.DefaultSocketChannelConfig.getSendBufferSize, io.netty.channel.socket.DefaultSocketChannelConfig.isTcpNoDelay, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.TCP_NODELAY, io.netty.channel.ChannelOption.SO_KEEPALIVE, io.netty.channel.ChannelOption.SO_REUSEADDR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 100
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.socket.DefaultSocketChannelConfig.setReceiveBufferSize, io.netty.channel.socket.DefaultSocketChannelConfig.setSendBufferSize, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.ChannelOption.TCP_NODELAY, io.netty.channel.ChannelOption.SO_KEEPALIVE, io.netty.channel.ChannelOption.SO_REUSEADDR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSendBufferSize() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getSendBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSoLinger() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getSoLinger, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getTrafficClass() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getTrafficClass, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isKeepAlive() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getKeepAlive, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReuseAddress() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTcpNoDelay() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.Socket.getTcpNoDelay, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.SocketChannelConfig setKeepAlive(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.setKeepAlive, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.Socket.setPerformancePreferences
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.setReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.setReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.setSendBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setSoLinger(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.Socket.setSoLinger, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setTcpNoDelay(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.setTcpNoDelay, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setTrafficClass(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.Socket.setTrafficClass, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAllowHalfClosure() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.allowHalfClosure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.SocketChannelConfig setAllowHalfClosure(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.socket.DefaultSocketChannelConfig.allowHalfClosure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
