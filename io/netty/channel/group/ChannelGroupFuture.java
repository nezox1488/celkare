package io.netty.channel.group;

// Декомпилировано с демаппингом из: io/netty/channel/group/ChannelGroupFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelGroupFuture implements io.netty.util.concurrent.Future, java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.group.ChannelGroup group();

    public abstract io.netty.channel.ChannelFuture find(io.netty.channel.Channel arg0);

    public abstract boolean isSuccess();

    public abstract io.netty.channel.group.ChannelGroupException cause();

    public abstract boolean isPartialSuccess();

    public abstract boolean isPartialFailure();

    public abstract io.netty.channel.group.ChannelGroupFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture await() throws java.lang.InterruptedException;

    public abstract io.netty.channel.group.ChannelGroupFuture awaitUninterruptibly();

    public abstract io.netty.channel.group.ChannelGroupFuture syncUninterruptibly();

    public abstract io.netty.channel.group.ChannelGroupFuture sync() throws java.lang.InterruptedException;

    public abstract java.util.Iterator iterator();

}
