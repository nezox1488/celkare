package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/SctpServerChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SctpServerChannel implements io.netty.channel.ServerChannel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.sctp.SctpServerChannelConfig config();

    public abstract java.net.InetSocketAddress localAddress();

    public abstract java.util.Set allLocalAddresses();

    public abstract io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0);

    public abstract io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0);

    public abstract io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1);

}
