package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/SctpChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SctpChannel implements io.netty.channel.Channel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.sctp.SctpServerChannel parent();

    public abstract com.sun.nio.sctp.Association association();

    public abstract java.net.InetSocketAddress localAddress();

    public abstract java.util.Set allLocalAddresses();

    public abstract io.netty.channel.sctp.SctpChannelConfig config();

    public abstract java.net.InetSocketAddress remoteAddress();

    public abstract java.util.Set allRemoteAddresses();

    public abstract io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0);

    public abstract io.netty.channel.ChannelFuture bindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0);

    public abstract io.netty.channel.ChannelFuture unbindAddress(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1);

}
