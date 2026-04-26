package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelProgressivePromise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelProgressivePromise implements io.netty.util.concurrent.ProgressivePromise, io.netty.channel.ChannelProgressiveFuture, io.netty.channel.ChannelPromise {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelProgressivePromise addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelProgressivePromise addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelProgressivePromise removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.channel.ChannelProgressivePromise removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.channel.ChannelProgressivePromise sync() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelProgressivePromise syncUninterruptibly();

    public abstract io.netty.channel.ChannelProgressivePromise await() throws java.lang.InterruptedException;

    public abstract io.netty.channel.ChannelProgressivePromise awaitUninterruptibly();

    public abstract io.netty.channel.ChannelProgressivePromise setSuccess(java.lang.Void arg0);

    public abstract io.netty.channel.ChannelProgressivePromise setSuccess();

    public abstract io.netty.channel.ChannelProgressivePromise setFailure(java.lang.Throwable arg0);

    public abstract io.netty.channel.ChannelProgressivePromise setProgress(long arg0, long arg1);

    public abstract io.netty.channel.ChannelProgressivePromise unvoid();

}
