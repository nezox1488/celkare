package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelOutboundHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelOutboundHandler implements io.netty.channel.ChannelHandler {

    // ========== МЕТОДЫ ==========

    public abstract void bind(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception;

    public abstract void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception;

    public abstract void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception;

    public abstract void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception;

    public abstract void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception;

    public abstract void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception;

    public abstract void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

}
