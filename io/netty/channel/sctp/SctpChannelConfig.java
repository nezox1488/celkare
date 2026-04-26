package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/SctpChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SctpChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract boolean isSctpNoDelay();

    public abstract io.netty.channel.sctp.SctpChannelConfig setSctpNoDelay(boolean arg0);

    public abstract int getSendBufferSize();

    public abstract io.netty.channel.sctp.SctpChannelConfig setSendBufferSize(int arg0);

    public abstract int getReceiveBufferSize();

    public abstract io.netty.channel.sctp.SctpChannelConfig setReceiveBufferSize(int arg0);

    public abstract com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams getInitMaxStreams();

    public abstract io.netty.channel.sctp.SctpChannelConfig setInitMaxStreams(com.sun.nio.sctp.SctpStandardSocketOptions$InitMaxStreams arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.sctp.SctpChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

}
