package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/DefaultServerSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultServerSocketChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.socket.ServerSocketChannelConfig {

    // ========== ПОЛЯ ==========
    protected final java.net.ServerSocket javaSocket;
    private volatile int backlog;

    // ========== МЕТОДЫ ==========

    public DefaultServerSocketChannelConfig(io.netty.channel.socket.ServerSocketChannel arg0, java.net.ServerSocket arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "javaSocket"
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.NetUtil.SOMAXCONN, io.netty.channel.socket.DefaultServerSocketChannelConfig.backlog, io.netty.channel.socket.DefaultServerSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.socket.DefaultServerSocketChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.SO_BACKLOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.socket.DefaultServerSocketChannelConfig.isReuseAddress, java.lang.Boolean.valueOf, io.netty.channel.socket.DefaultServerSocketChannelConfig.getBacklog
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.SO_BACKLOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.socket.DefaultServerSocketChannelConfig.setReceiveBufferSize, java.lang.Boolean.booleanValue, io.netty.channel.socket.DefaultServerSocketChannelConfig.setReuseAddress
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.SO_BACKLOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReuseAddress() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.ServerSocket.getReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.ServerSocket.setReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.ServerSocket.getReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.net.ServerSocket.setReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.ServerSocket.setPerformancePreferences
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.javaSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBacklog() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.backlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setBacklog(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "backlog: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.socket.DefaultServerSocketChannelConfig.backlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.DefaultServerSocketChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
