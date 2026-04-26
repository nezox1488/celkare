package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelProgressiveFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelProgressiveFuture implements io.netty.channel.ChannelFuture, io.netty.util.concurrent.ProgressiveFuture {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelProgressiveFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelProgressiveFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelProgressiveFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelProgressiveFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelProgressiveFuture sync() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelProgressiveFuture syncUninterruptibly();

    public abstract io.netty.channel.ChannelProgressiveFuture await() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelProgressiveFuture awaitUninterruptibly();

}
