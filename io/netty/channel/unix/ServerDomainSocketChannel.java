package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/ServerDomainSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ServerDomainSocketChannel implements io.netty.channel.ServerChannel, io.netty.channel.unix.UnixChannel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.unix.DomainSocketAddress remoteAddress();

    public abstract io.netty.channel.unix.DomainSocketAddress localAddress();

}
