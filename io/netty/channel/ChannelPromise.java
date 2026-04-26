package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelPromise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelPromise implements io.netty.channel.ChannelFuture, io.netty.util.concurrent.Promise {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.Channel channel();

    public abstract io.netty.channel.ChannelPromise setSuccess(java.lang.Void arg0);

    public abstract io.netty.channel.ChannelPromise setSuccess();

    public abstract boolean trySuccess();

    public abstract io.netty.channel.ChannelPromise setFailure(java.lang.Throwable arg0);

    public abstract io.netty.channel.ChannelPromise addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelPromise addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelPromise removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelPromise removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelPromise sync() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelPromise syncUninterruptibly();

    public abstract io.netty.channel.ChannelPromise await() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelPromise awaitUninterruptibly();

    public abstract io.netty.channel.ChannelPromise unvoid();

}
