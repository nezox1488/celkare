package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/LastBulkStringRedisContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LastBulkStringRedisContent implements io.netty.handler.codec.redis.BulkStringRedisContent {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.redis.LastBulkStringRedisContent EMPTY_LAST_CONTENT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent copy();

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent duplicate();

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent retainedDuplicate();

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent retain();

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent retain(int arg0);

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent touch();

    public abstract io.netty.handler.codec.redis.LastBulkStringRedisContent touch(java.lang.Object arg0);

}
