package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/DatagramChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DatagramChannel implements io.netty.channel.Channel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.socket.DatagramChannelConfig config();

    public abstract java.net.InetSocketAddress localAddress();

    public abstract java.net.InetSocketAddress remoteAddress();

    public abstract boolean isConnected();

    public abstract io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0);

    public abstract io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1);

    public abstract io.netty.channel.ChannelFuture joinGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2);

    public abstract io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2);

    public abstract io.netty.channel.ChannelFuture joinGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0);

    public abstract io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1);

    public abstract io.netty.channel.ChannelFuture leaveGroup(java.net.InetSocketAddress arg0, java.net.NetworkInterface arg1, io.netty.channel.ChannelPromise arg2);

    public abstract io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2);

    public abstract io.netty.channel.ChannelFuture leaveGroup(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2);

    public abstract io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.NetworkInterface arg1, java.net.InetAddress arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1);

    public abstract io.netty.channel.ChannelFuture block(java.net.InetAddress arg0, java.net.InetAddress arg1, io.netty.channel.ChannelPromise arg2);

}
