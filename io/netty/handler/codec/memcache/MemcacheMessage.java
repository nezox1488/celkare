package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/MemcacheMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface MemcacheMessage implements io.netty.handler.codec.memcache.MemcacheObject, io.netty.util.ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.memcache.MemcacheMessage retain();

    public abstract io.netty.handler.codec.memcache.MemcacheMessage retain(int arg0);

    public abstract io.netty.handler.codec.memcache.MemcacheMessage touch();

    public abstract io.netty.handler.codec.memcache.MemcacheMessage touch(java.lang.Object arg0);

}
