package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/Channel$Unsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Channel$Unsafe {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.RecvByteBufAllocator$Handle recvBufAllocHandle();

    public abstract java.net.SocketAddress localAddress();

    public abstract java.net.SocketAddress remoteAddress();

    public abstract void register(io.netty.channel.EventLoop arg0, io.netty.channel.ChannelPromise arg1);

    public abstract void bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2);

    public abstract void disconnect(io.netty.channel.ChannelPromise arg0);

    public abstract void close(io.netty.channel.ChannelPromise arg0);

    public abstract void closeForcibly();

    public abstract void deregister(io.netty.channel.ChannelPromise arg0);

    public abstract void beginRead();

    public abstract void write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1);

    public abstract void flush();

    public abstract io.netty.channel.ChannelPromise voidPromise();

    public abstract io.netty.channel.ChannelOutboundBuffer outboundBuffer();

}
