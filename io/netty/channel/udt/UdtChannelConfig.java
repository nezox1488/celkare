package io.netty.channel.udt;

// Декомпилировано с демаппингом из: io/netty/channel/udt/UdtChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface UdtChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract int getProtocolReceiveBufferSize();

    public abstract int getProtocolSendBufferSize();

    public abstract int getReceiveBufferSize();

    public abstract int getSendBufferSize();

    public abstract int getSoLinger();

    public abstract int getSystemReceiveBufferSize();

    public abstract int getSystemSendBufferSize();

    public abstract boolean isReuseAddress();

    public abstract io.netty.channel.udt.UdtChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setProtocolReceiveBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setProtocolSendBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setReceiveBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setReuseAddress(boolean arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setSendBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setSoLinger(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setSystemReceiveBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtChannelConfig setSystemSendBufferSize(int arg0);

}
