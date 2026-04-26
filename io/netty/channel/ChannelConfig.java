package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Map getOptions();

    public abstract boolean setOptions(java.util.Map arg0);

    public abstract java.lang.Object getOption(io.netty.channel.ChannelOption arg0);

    public abstract boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1);

    public abstract int getConnectTimeoutMillis();

    public abstract io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract int getMaxMessagesPerRead();

    public abstract io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract int getWriteSpinCount();

    public abstract io.netty.channel.ChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.buffer.ByteBufAllocator getAllocator();

    public abstract io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.RecvByteBufAllocator getRecvByteBufAllocator();

    public abstract io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract boolean isAutoRead();

    public abstract io.netty.channel.ChannelConfig setAutoRead(boolean arg0);

    public abstract boolean isAutoClose();

    public abstract io.netty.channel.ChannelConfig setAutoClose(boolean arg0);

    public abstract int getWriteBufferHighWaterMark();

    public abstract io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract int getWriteBufferLowWaterMark();

    public abstract io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.MessageSizeEstimator getMessageSizeEstimator();

    public abstract io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.WriteBufferWaterMark getWriteBufferWaterMark();

    public abstract io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

}
