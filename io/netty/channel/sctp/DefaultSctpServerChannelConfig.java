package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/DefaultSctpServerChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSctpServerChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.sctp.SctpServerChannelConfig {

    // ========== ПОЛЯ ==========
    private final com.sun.nio.sctp.SctpServerChannel javaChannel;
    private volatile int backlog;

    // ========== МЕТОДЫ ==========

    public DefaultSctpServerChannelConfig(io.netty.channel.sctp.SctpServerChannel arg0, com.sun.nio.sctp.SctpServerChannel arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "javaChannel"
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.NetUtil.SOMAXCONN, io.netty.channel.sctp.DefaultSctpServerChannelConfig.backlog, io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.sctp.DefaultSctpServerChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.sctp.SctpChannelOption.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.getReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.sctp.DefaultSctpServerChannelConfig.getSendBufferSize, io.netty.channel.sctp.DefaultSctpServerChannelConfig.getInitMaxStreams, io.netty.channel.DefaultChannelConfig.getOption
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.sctp.SctpChannelOption.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.sctp.DefaultSctpServerChannelConfig.setReceiveBufferSize, io.netty.channel.sctp.DefaultSctpServerChannelConfig.setSendBufferSize, io.netty.channel.sctp.DefaultSctpServerChannelConfig.setInitMaxStreams
        // Доступ к полям: io.netty.channel.ChannelOption.SO_RCVBUF, io.netty.channel.ChannelOption.SO_SNDBUF, io.netty.channel.sctp.SctpChannelOption.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getSendBufferSize() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.getOption, java.lang.Integer.intValue, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_SNDBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.valueOf, com.sun.nio.sctp.SctpServerChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_SNDBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.getOption, java.lang.Integer.intValue, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.valueOf, com.sun.nio.sctp.SctpServerChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams getInitMaxStreams() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.getOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setInitMaxStreams(com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.nio.sctp.SctpServerChannel.setOption, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.javaChannel, com.sun.nio.sctp.SctpStandardSocketOptions.SCTP_INIT_MAXSTREAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBacklog() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.backlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setBacklog(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "backlog: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.sctp.DefaultSctpServerChannelConfig.backlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpServerChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.DefaultSctpServerChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
