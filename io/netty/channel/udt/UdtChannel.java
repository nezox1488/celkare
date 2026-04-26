package io.netty.channel.udt;

// Декомпилировано с демаппингом из: io/netty/channel/udt/UdtChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface UdtChannel implements io.netty.channel.Channel {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.udt.UdtChannelConfig config();

    public abstract java.net.InetSocketAddress localAddress();

    public abstract java.net.InetSocketAddress remoteAddress();

}
