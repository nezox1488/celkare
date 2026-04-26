package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/SocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SocketChannel implements io.netty.channel.socket.DuplexChannel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.socket.ServerSocketChannel parent();

    public abstract io.netty.channel.socket.SocketChannelConfig config();

    public abstract java.net.InetSocketAddress localAddress();

    public abstract java.net.InetSocketAddress remoteAddress();

}
