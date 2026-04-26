package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueServerChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class KQueueServerChannelConfig extends io.netty.channel.kqueue.KQueueChannelConfig implements io.netty.channel.socket.ServerSocketChannelConfig {

    // ========== ПОЛЯ ==========
    protected final io.netty.channel.kqueue.AbstractKQueueChannel channel;
    private volatile int backlog;

    // ========== МЕТОДЫ ==========

    KQueueServerChannelConfig(io.netty.channel.kqueue.AbstractKQueueChannel arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.<init>
        // Доступ к полям: io.netty.util.NetUtil.SOMAXCONN, io.netty.channel.kqueue.KQueueServerChannelConfig.backlog, io.netty.channel.kqueue.KQueueServerChannelConfig.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.getOptions, io.netty.channel.kqueue.KQueueServerChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.SO_BACKLOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.kqueue.KQueueServerChannelConfig.isReuseAddress, java.lang.Boolean.valueOf, io.netty.channel.kqueue.KQueueServerChannelConfig.getBacklog
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.SO_BACKLOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.kqueue.KQueueServerChannelConfig.setReceiveBufferSize, java.lang.Boolean.booleanValue, io.netty.channel.kqueue.KQueueServerChannelConfig.setReuseAddress
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_REUSEADDR, io.netty.channel.ChannelOption.SO_BACKLOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReuseAddress() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerChannelConfig.channel, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setReuseAddress, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerChannelConfig.channel, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.getReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerChannelConfig.channel, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.setReceiveBufferSize, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerChannelConfig.channel, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBacklog() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerChannelConfig.backlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setBacklog(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "backlog: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerChannelConfig.backlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setRcvAllocTransportProvidesGuess(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setRcvAllocTransportProvidesGuess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig setRcvAllocTransportProvidesGuess(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setRcvAllocTransportProvidesGuess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setPerformancePreferences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setReuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig setBacklog(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerChannelConfig.setBacklog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
