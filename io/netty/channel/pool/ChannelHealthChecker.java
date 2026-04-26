package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/ChannelHealthChecker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelHealthChecker {

    // ========== ПОЛЯ ==========
    public static final io.netty.channel.pool.ChannelHealthChecker ACTIVE;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.Future isHealthy(io.netty.channel.Channel arg0);

}
