package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelHandler {

    // ========== МЕТОДЫ ==========

    public abstract void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public abstract void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception;

}
