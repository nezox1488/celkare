package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelInboundHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelInboundHandler implements io.netty.channel.ChannelHandler {

    // ========== МЕТОДЫ ==========

    public abstract void channelRegistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void channelUnregistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception;

    public abstract void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception;

    public abstract void channelWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception;

}
