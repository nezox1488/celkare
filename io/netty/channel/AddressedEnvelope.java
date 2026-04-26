package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AddressedEnvelope.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface AddressedEnvelope implements io.netty.util.ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object content();

    public abstract java.net.SocketAddress sender();

    public abstract java.net.SocketAddress recipient();

    public abstract io.netty.channel.AddressedEnvelope retain();

    public abstract io.netty.channel.AddressedEnvelope retain(int arg0);

    public abstract io.netty.channel.AddressedEnvelope touch();

    public abstract io.netty.channel.AddressedEnvelope touch(java.lang.Object arg0);

}
