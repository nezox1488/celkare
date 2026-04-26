package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/SocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SocketChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract boolean isTcpNoDelay();

    public abstract io.netty.channel.socket.SocketChannelConfig setTcpNoDelay(boolean arg0);

    public abstract int getSoLinger();

    public abstract io.netty.channel.socket.SocketChannelConfig setSoLinger(int arg0);

    public abstract int getSendBufferSize();

    public abstract io.netty.channel.socket.SocketChannelConfig setSendBufferSize(int arg0);

    public abstract int getReceiveBufferSize();

    public abstract io.netty.channel.socket.SocketChannelConfig setReceiveBufferSize(int arg0);

    public abstract boolean isKeepAlive();

    public abstract io.netty.channel.socket.SocketChannelConfig setKeepAlive(boolean arg0);

    public abstract int getTrafficClass();

    public abstract io.netty.channel.socket.SocketChannelConfig setTrafficClass(int arg0);

    public abstract boolean isReuseAddress();

    public abstract io.netty.channel.socket.SocketChannelConfig setReuseAddress(boolean arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setPerformancePreferences(int arg0, int arg1, int arg2);

    public abstract boolean isAllowHalfClosure();

    public abstract io.netty.channel.socket.SocketChannelConfig setAllowHalfClosure(boolean arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.socket.SocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

}
