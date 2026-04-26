package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/DatagramChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DatagramChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract int getSendBufferSize();

    public abstract io.netty.channel.socket.DatagramChannelConfig setSendBufferSize(int arg0);

    public abstract int getReceiveBufferSize();

    public abstract io.netty.channel.socket.DatagramChannelConfig setReceiveBufferSize(int arg0);

    public abstract int getTrafficClass();

    public abstract io.netty.channel.socket.DatagramChannelConfig setTrafficClass(int arg0);

    public abstract boolean isReuseAddress();

    public abstract io.netty.channel.socket.DatagramChannelConfig setReuseAddress(boolean arg0);

    public abstract boolean isBroadcast();

    public abstract io.netty.channel.socket.DatagramChannelConfig setBroadcast(boolean arg0);

    public abstract boolean isLoopbackModeDisabled();

    public abstract io.netty.channel.socket.DatagramChannelConfig setLoopbackModeDisabled(boolean arg0);

    public abstract int getTimeToLive();

    public abstract io.netty.channel.socket.DatagramChannelConfig setTimeToLive(int arg0);

    public abstract java.net.InetAddress getInterface();

    public abstract io.netty.channel.socket.DatagramChannelConfig setInterface(java.net.InetAddress arg0);

    public abstract java.net.NetworkInterface getNetworkInterface();

    public abstract io.netty.channel.socket.DatagramChannelConfig setNetworkInterface(java.net.NetworkInterface arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.socket.DatagramChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

}
