package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/FullBinaryMemcacheRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FullBinaryMemcacheRequest implements io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest, io.netty.handler.codec.memcache.FullMemcacheMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest copy();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest duplicate();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest retainedDuplicate();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest retain(int arg0);

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest retain();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest touch();

    public abstract io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest touch(java.lang.Object arg0);

}
