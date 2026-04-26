package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/FullBinaryMemcacheResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FullBinaryMemcacheResponse implements io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse, io.netty.handler.codec.memcache.FullMemcacheMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse copy();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse duplicate();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse retainedDuplicate();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse retain(int arg0);

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse retain();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse touch();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse touch(java.lang.Object arg0);

}
