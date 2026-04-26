package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/ChannelPool.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelPool implements java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.Future acquire();

    public abstract io.netty.util.concurrent.Future acquire(io.netty.util.concurrent.Promise arg0);

    public abstract io.netty.util.concurrent.Future release(io.netty.channel.Channel arg0);

    public abstract io.netty.util.concurrent.Future release(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1);

    public abstract void close();

}
