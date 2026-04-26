package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/DomainSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DomainSocketChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

    public abstract io.netty.channel.unix.DomainSocketChannelConfig setReadMode(io.netty.channel.unix.DomainSocketReadMode arg0);

    public abstract io.netty.channel.unix.DomainSocketReadMode getReadMode();

}
