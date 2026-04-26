package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelOutboundInvoker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelOutboundInvoker {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0);

    public abstract io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0);

    public abstract io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1);

    public abstract io.netty.channel.ChannelFuture disconnect();

    public abstract io.netty.channel.ChannelFuture close();

    public abstract io.netty.channel.ChannelFuture deregister();

    public abstract io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2);

    public abstract io.netty.channel.ChannelFuture disconnect(io.netty.channel.ChannelPromise arg0);

    public abstract io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0);

    public abstract io.netty.channel.ChannelFuture deregister(io.netty.channel.ChannelPromise arg0);

    public abstract io.netty.channel.ChannelOutboundInvoker read();

    public abstract io.netty.channel.ChannelFuture write(java.lang.Object arg0);

    public abstract io.netty.channel.ChannelFuture write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelOutboundInvoker flush();

    public abstract io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0);

    public abstract io.netty.channel.ChannelPromise newPromise();

    public abstract io.netty.channel.ChannelProgressivePromise newProgressivePromise();

    public abstract io.netty.channel.ChannelFuture newSucceededFuture();

    public abstract io.netty.channel.ChannelFuture newFailedFuture(java.lang.Throwable arg0);

    public abstract io.netty.channel.ChannelPromise voidPromise();

}
