package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/ServerSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ServerSocketChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract int getBacklog();

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setBacklog(int arg0);

    public abstract boolean isReuseAddress();

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setReuseAddress(boolean arg0);

    public abstract int getReceiveBufferSize();

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setReceiveBufferSize(int arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.socket.ServerSocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

}
