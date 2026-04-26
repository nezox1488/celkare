package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/DefaultSctpChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSctpChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.sctp.SctpChannelConfig {

    // ========== ПОЛЯ ==========
    private final com.sun.nio.sctp.SctpChannel javaChannel;

    // ========== МЕТОДЫ ==========

    public DefaultSctpChannelConfig(io.netty.channel.sctp.SctpChannel arg0, com.sun.nio.sctp.SctpChannel arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "javaChannel"
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, java.lang.NullPointerException.<init>, io.netty.util.internal.PlatformDependent.canEnableTcpNoDelayByDefault, io.netty.channel.sctp.DefaultSctpChannelConfig.setSctpNoDelay
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.sctp.DefaultSctpChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.sctp.SctpChannelOption.SCTP_NODELAY, io.netty.channel.sctp.SctpChannelOption.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.sctp.DefaultSctpChannelConfig.getSendBufferSize, io.netty.channel.sctp.DefaultSctpChannelConfig.isSctpNoDelay, java.lang.Boolean.valueOf
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.sctp.SctpChannelOption.SCTP_NODELAY, io.netty.channel.sctp.SctpChannelOption.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.sctp.DefaultSctpChannelConfig.setReceiveBufferSize, io.netty.channel.sctp.DefaultSctpChannelConfig.setSendBufferSize, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.sctp.SctpChannelOption.SCTP_NODELAY, io.netty.channel.sctp.SctpChannelOption.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSctpNoDelay() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getOption, java.lang.Boolean.booleanValue, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SCTP_NODELAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.sctp.SctpChannelConfig setSctpNoDelay(boolean arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Boolean.valueOf, com.sun.nio.sctp.SctpChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SCTP_NODELAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSendBufferSize() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getOption, java.lang.Integer.intValue, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_SNDBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.sctp.SctpChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.valueOf, com.sun.nio.sctp.SctpChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_SNDBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getOption, java.lang.Integer.intValue, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.sctp.SctpChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.valueOf, com.sun.nio.sctp.SctpChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams getInitMaxStreams() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.getOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setInitMaxStreams(com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.nio.sctp.SctpChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
