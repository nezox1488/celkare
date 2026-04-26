package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EpollChannelConfig extends io.netty.channel.DefaultChannelConfig {

    // ========== ПОЛЯ ==========
    final io.netty.channel.epoll.AbstractEpollChannel channel;
    private volatile long maxBytesPerGatheringWrite;

    // ========== МЕТОДЫ ==========

    EpollChannelConfig(io.netty.channel.epoll.AbstractEpollChannel arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>
        // Доступ к полям: io.netty.channel.unix.Limits.SSIZE_MAX, io.netty.channel.epoll.EpollChannelConfig.maxBytesPerGatheringWrite, io.netty.channel.epoll.EpollChannelConfig.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.epoll.EpollChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.epoll.EpollChannelOption.EPOLL_MODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.getEpollMode, io.netty.channel.DefaultChannelConfig.getOption
        // Доступ к полям: io.netty.channel.epoll.EpollChannelOption.EPOLL_MODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.validate, io.netty.channel.epoll.EpollChannelConfig.setEpollMode, io.netty.channel.DefaultChannelConfig.setOption
        // Доступ к полям: io.netty.channel.epoll.EpollChannelOption.EPOLL_MODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.epoll.EpollChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "allocator.newHandle() must ret..."
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator.newHandle, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollMode getEpollMode() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isFlagSet
        // Доступ к полям: io.netty.channel.epoll.EpollChannelConfig.channel, io.netty.channel.epoll.Native.EPOLLET, io.netty.channel.epoll.EpollMode.EDGE_TRIGGERED, io.netty.channel.epoll.EpollMode.LEVEL_TRIGGERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig setEpollMode(io.netty.channel.epoll.EpollMode arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "mode"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.epoll.EpollMode.ordinal, io.netty.channel.epoll.EpollChannelConfig.checkChannelNotRegistered, io.netty.channel.epoll.AbstractEpollChannel.setFlag, io.netty.channel.epoll.AbstractEpollChannel.clearFlag
        // Доступ к полям: io.netty.channel.epoll.EpollChannelConfig$1.$SwitchMap$io$netty$channel$epoll$EpollMode, io.netty.channel.epoll.EpollChannelConfig.channel, io.netty.channel.epoll.Native.EPOLLET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkChannelNotRegistered() {
        // Байткод инструкций: 11
        // Строковые константы: "EpollMode can only be changed ..."
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isRegistered, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollChannelConfig.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void autoReadCleared() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.clearEpollIn
        // Доступ к полям: io.netty.channel.epoll.EpollChannelConfig.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setMaxBytesPerGatheringWrite(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.epoll.EpollChannelConfig.maxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final long getMaxBytesPerGatheringWrite() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollChannelConfig.maxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.EpollChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
