package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/ServerSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ServerSocketChannel implements io.netty.channel.ServerChannel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.socket.ServerSocketChannelConfig config();

    public abstract java.net.InetSocketAddress localAddress();

    public abstract java.net.InetSocketAddress remoteAddress();

}
