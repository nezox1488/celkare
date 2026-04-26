package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisMessagePool.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface RedisMessagePool {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.redis.SimpleStringRedisMessage getSimpleString(java.lang.String arg0);

    public abstract io.netty.handler.codec.redis.SimpleStringRedisMessage getSimpleString(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.redis.ErrorRedisMessage getError(java.lang.String arg0);

    public abstract io.netty.handler.codec.redis.ErrorRedisMessage getError(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.redis.IntegerRedisMessage getInteger(long arg0);

    public abstract io.netty.handler.codec.redis.IntegerRedisMessage getInteger(io.netty.buffer.ByteBuf arg0);

    public abstract byte[] getByteBufOfInteger(long arg0);

}
