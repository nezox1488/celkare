package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface BinaryMemcacheResponse implements io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage {

    // ========== МЕТОДЫ ==========

    public abstract short status();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse setStatus(short arg0);

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse retain();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse retain(int arg0);

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse touch();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse touch(java.lang.Object arg0);

}
