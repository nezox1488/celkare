package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/ChannelPoolHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelPoolHandler {

    // ========== МЕТОДЫ ==========

    public abstract void channelReleased(io.netty.channel.Channel arg0) throws java.lang.Exception;

    public abstract void channelAcquired(io.netty.channel.Channel arg0) throws java.lang.Exception;

    public abstract void channelCreated(io.netty.channel.Channel arg0) throws java.lang.Exception;

}
