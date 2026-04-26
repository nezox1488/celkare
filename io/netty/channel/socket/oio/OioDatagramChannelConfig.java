package io.netty.channel.socket.oio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/oio/OioDatagramChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface OioDatagramChannelConfig implements io.netty.channel.socket.DatagramChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setSoTimeout(int arg0);

    public abstract int getSoTimeout();

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setSendBufferSize(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setReceiveBufferSize(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setTrafficClass(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setReuseAddress(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setBroadcast(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setLoopbackModeDisabled(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setTimeToLive(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setInterface(java.net.InetAddress arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setNetworkInterface(java.net.NetworkInterface arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.socket.oio.OioDatagramChannelConfig setWriteBufferLowWaterMark(int arg0);

}
