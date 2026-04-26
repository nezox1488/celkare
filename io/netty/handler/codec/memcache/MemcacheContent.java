package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/MemcacheContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface MemcacheContent implements io.netty.handler.codec.memcache.MemcacheObject, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.memcache.MemcacheContent copy();

    public abstract io.netty.handler.codec.memcache.MemcacheContent duplicate();

    public abstract io.netty.handler.codec.memcache.MemcacheContent retainedDuplicate();

    public abstract io.netty.handler.codec.memcache.MemcacheContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.memcache.MemcacheContent retain();

    public abstract io.netty.handler.codec.memcache.MemcacheContent retain(int arg0);

    public abstract io.netty.handler.codec.memcache.MemcacheContent touch();

    public abstract io.netty.handler.codec.memcache.MemcacheContent touch(java.lang.Object arg0);

}
