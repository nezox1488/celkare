package io.netty.channel.socket.oio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/oio/OioSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface OioSocketChannelConfig implements io.netty.channel.socket.SocketChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setSoTimeout(int arg0);

    public abstract int getSoTimeout();

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setTcpNoDelay(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setSoLinger(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setSendBufferSize(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setReceiveBufferSize(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setKeepAlive(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setTrafficClass(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setReuseAddress(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setAllowHalfClosure(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.socket.oio.OioSocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

}
