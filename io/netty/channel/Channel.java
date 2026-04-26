package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/Channel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Channel implements io.netty.util.AttributeMap, io.netty.channel.ChannelOutboundInvoker, java.lang.Comparable {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelId method10();

    public abstract io.netty.channel.EventLoop eventLoop();

    public abstract io.netty.channel.Channel parent();

    public abstract io.netty.channel.ChannelConfig config();

    public abstract boolean isOpen();

    public abstract boolean isRegistered();

    public abstract boolean isActive();

    public abstract io.netty.channel.ChannelMetadata metadata();

    public abstract java.net.SocketAddress localAddress();

    public abstract java.net.SocketAddress remoteAddress();

    public abstract io.netty.channel.ChannelFuture closeFuture();

    public abstract boolean isWritable();

    public abstract long bytesBeforeUnwritable();

    public abstract long bytesBeforeWritable();

    public abstract io.netty.channel.Channel$Unsafe unsafe();

    public abstract io.netty.channel.ChannelPipeline pipeline();

    public abstract io.netty.buffer.ByteBufAllocator alloc();

    public abstract io.netty.channel.Channel read();

    public abstract io.netty.channel.Channel flush();

}
