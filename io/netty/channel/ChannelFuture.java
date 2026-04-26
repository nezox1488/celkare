package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelFuture implements io.netty.util.concurrent.Future {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.Channel channel();

    public abstract io.netty.channel.ChannelFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelFuture sync() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelFuture syncUninterruptibly();

    public abstract io.netty.channel.ChannelFuture await() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelFuture awaitUninterruptibly();

    public abstract boolean isVoid();

}
