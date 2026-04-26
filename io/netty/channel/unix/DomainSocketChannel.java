package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/DomainSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DomainSocketChannel implements io.netty.channel.unix.UnixChannel, io.netty.channel.socket.DuplexChannel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.unix.DomainSocketAddress remoteAddress();

    public abstract io.netty.channel.unix.DomainSocketAddress localAddress();

    public abstract io.netty.channel.unix.DomainSocketChannelConfig config();

}
