package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/LastMemcacheContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LastMemcacheContent implements io.netty.handler.codec.memcache.MemcacheContent {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.memcache.LastMemcacheContent EMPTY_LAST_CONTENT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent copy();

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent duplicate();

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent retainedDuplicate();

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent retain(int arg0);

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent retain();

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent touch();

    public abstract io.netty.handler.codec.memcache.LastMemcacheContent touch(java.lang.Object arg0);

}
