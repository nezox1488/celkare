package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/EventLoopGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface EventLoopGroup implements io.netty.util.concurrent.EventExecutorGroup {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.EventLoop next();

    public abstract io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0);

    public abstract io.netty.channel.ChannelFuture register(io.netty.channel.ChannelPromise arg0);

    public abstract io.netty.channel.ChannelFuture register(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1);

}
