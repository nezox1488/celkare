package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/DuplexChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DuplexChannel implements io.netty.channel.Channel {

    // ========== МЕТОДЫ ==========

    public abstract boolean isInputShutdown();

    public abstract io.netty.channel.ChannelFuture shutdownInput();

    public abstract io.netty.channel.ChannelFuture shutdownInput(io.netty.channel.ChannelPromise arg0);

    public abstract boolean isOutputShutdown();

    public abstract io.netty.channel.ChannelFuture shutdownOutput();

    public abstract io.netty.channel.ChannelFuture shutdownOutput(io.netty.channel.ChannelPromise arg0);

    public abstract boolean isShutdown();

    public abstract io.netty.channel.ChannelFuture shutdown();

    public abstract io.netty.channel.ChannelFuture shutdown(io.netty.channel.ChannelPromise arg0);

}
