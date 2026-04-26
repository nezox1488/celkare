package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/BulkStringRedisContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface BulkStringRedisContent implements io.netty.handler.codec.redis.RedisMessage, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent copy();

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent duplicate();

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent retainedDuplicate();

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent retain();

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent retain(int arg0);

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent touch();

    public abstract io.netty.handler.codec.redis.BulkStringRedisContent touch(java.lang.Object arg0);

}
