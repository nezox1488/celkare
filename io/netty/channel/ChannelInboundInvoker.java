package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelInboundInvoker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelInboundInvoker {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelRegistered();

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelUnregistered();

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelActive();

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelInactive();

    public abstract io.netty.channel.ChannelInboundInvoker fireExceptionCaught(java.lang.Throwable arg0);

    public abstract io.netty.channel.ChannelInboundInvoker fireUserEventTriggered(java.lang.Object arg0);

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelRead(java.lang.Object arg0);

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelReadComplete();

    public abstract io.netty.channel.ChannelInboundInvoker fireChannelWritabilityChanged();

}
