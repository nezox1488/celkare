package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/SctpServerChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SctpServerChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract int getBacklog();

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setBacklog(int arg0);

    public abstract int getSendBufferSize();

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setSendBufferSize(int arg0);

    public abstract int getReceiveBufferSize();

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setReceiveBufferSize(int arg0);

    public abstract com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams getInitMaxStreams();

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setInitMaxStreams(com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.sctp.SctpServerChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

}
