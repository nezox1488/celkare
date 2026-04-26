package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelPipeline.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelPipeline implements io.netty.channel.ChannelInboundInvoker, io.netty.channel.ChannelOutboundInvoker, java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelPipeline addFirst(java.lang.String arg0, io.netty.channel.ChannelHandler arg1);

    public abstract io.netty.channel.ChannelPipeline addFirst(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelPipeline addLast(java.lang.String arg0, io.netty.channel.ChannelHandler arg1);

    public abstract io.netty.channel.ChannelPipeline addLast(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelPipeline addBefore(java.lang.String arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelPipeline addBefore(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, java.lang.String arg2, io.netty.channel.ChannelHandler arg3);

    public abstract io.netty.channel.ChannelPipeline addAfter(java.lang.String arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelPipeline addAfter(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, java.lang.String arg2, io.netty.channel.ChannelHandler arg3);

    public abstract io.netty.channel.ChannelPipeline addFirst(io.netty.channel.ChannelHandler[] arg0);

    public abstract io.netty.channel.ChannelPipeline addFirst(io.netty.util.concurrent.EventExecutorGroup arg0, io.netty.channel.ChannelHandler[] arg1);

    public abstract io.netty.channel.ChannelPipeline addLast(io.netty.channel.ChannelHandler[] arg0);

    public abstract io.netty.channel.ChannelPipeline addLast(io.netty.util.concurrent.EventExecutorGroup arg0, io.netty.channel.ChannelHandler[] arg1);

    public abstract io.netty.channel.ChannelPipeline remove(io.netty.channel.ChannelHandler arg0);

    public abstract io.netty.channel.ChannelHandler remove(java.lang.String arg0);

    public abstract io.netty.channel.ChannelHandler remove(java.lang.Class arg0);

    public abstract io.netty.channel.ChannelHandler removeFirst();

    public abstract io.netty.channel.ChannelHandler removeLast();

    public abstract io.netty.channel.ChannelPipeline replace(io.netty.channel.ChannelHandler arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelHandler replace(java.lang.String arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelHandler replace(java.lang.Class arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2);

    public abstract io.netty.channel.ChannelHandler first();

    public abstract io.netty.channel.ChannelHandlerContext firstContext();

    public abstract io.netty.channel.ChannelHandler last();

    public abstract io.netty.channel.ChannelHandlerContext lastContext();

    public abstract io.netty.channel.ChannelHandler get(java.lang.String arg0);

    public abstract io.netty.channel.ChannelHandler get(java.lang.Class arg0);

    public abstract io.netty.channel.ChannelHandlerContext context(io.netty.channel.ChannelHandler arg0);

    public abstract io.netty.channel.ChannelHandlerContext context(java.lang.String arg0);

    public abstract io.netty.channel.ChannelHandlerContext context(java.lang.Class arg0);

    public abstract io.netty.channel.Channel channel();

    public abstract java.util.List names();

    public abstract java.util.Map toMap();

    public abstract io.netty.channel.ChannelPipeline fireChannelRegistered();

    public abstract io.netty.channel.ChannelPipeline fireChannelUnregistered();

    public abstract io.netty.channel.ChannelPipeline fireChannelActive();

    public abstract io.netty.channel.ChannelPipeline fireChannelInactive();

    public abstract io.netty.channel.ChannelPipeline fireExceptionCaught(java.lang.Throwable arg0);

    public abstract io.netty.channel.ChannelPipeline fireUserEventTriggered(java.lang.Object arg0);

    public abstract io.netty.channel.ChannelPipeline fireChannelRead(java.lang.Object arg0);

    public abstract io.netty.channel.ChannelPipeline fireChannelReadComplete();

    public abstract io.netty.channel.ChannelPipeline fireChannelWritabilityChanged();

    public abstract io.netty.channel.ChannelPipeline flush();

}
