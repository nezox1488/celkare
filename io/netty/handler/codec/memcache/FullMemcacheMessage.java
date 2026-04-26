package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/FullMemcacheMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FullMemcacheMessage implements io.netty.handler.codec.memcache.MemcacheMessage, io.netty.handler.codec.memcache.LastMemcacheContent {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage copy();

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage duplicate();

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage retainedDuplicate();

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage retain(int arg0);

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage retain();

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage touch();

    public abstract io.netty.handler.codec.memcache.FullMemcacheMessage touch(java.lang.Object arg0);

}
