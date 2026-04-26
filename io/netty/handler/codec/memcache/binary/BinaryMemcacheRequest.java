package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface BinaryMemcacheRequest implements io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage {

    // ========== МЕТОДЫ ==========

    public abstract short reserved();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest setReserved(short arg0);

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest retain();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest retain(int arg0);

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest touch();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest touch(java.lang.Object arg0);

}
