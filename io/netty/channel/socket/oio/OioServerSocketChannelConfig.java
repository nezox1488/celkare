package io.netty.channel.socket.oio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/oio/OioServerSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface OioServerSocketChannelConfig implements io.netty.channel.socket.ServerSocketChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setSoTimeout(int arg0);

    public abstract int getSoTimeout();

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setBacklog(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setReuseAddress(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setReceiveBufferSize(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.socket.oio.OioServerSocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

}
