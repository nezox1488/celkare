package io.netty.channel.udt;

// Декомпилировано с демаппингом из: io/netty/channel/udt/UdtServerChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface UdtServerChannelConfig implements io.netty.channel.udt.UdtChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract int getBacklog();

    public abstract io.netty.channel.udt.UdtServerChannelConfig setBacklog(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setProtocolReceiveBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setProtocolSendBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setReceiveBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setReuseAddress(boolean arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setSendBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setSoLinger(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setSystemReceiveBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setSystemSendBufferSize(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.udt.UdtServerChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

}
