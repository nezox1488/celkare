package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface BinaryMemcacheMessage implements io.netty.handler.codec.memcache.MemcacheMessage {

    // ========== МЕТОДЫ ==========

    public abstract byte magic();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setMagic(byte arg0);

    public abstract byte opcode();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setOpcode(byte arg0);

    public abstract short keyLength();

    public abstract byte extrasLength();

    public abstract byte dataType();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setDataType(byte arg0);

    public abstract int totalBodyLength();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setTotalBodyLength(int arg0);

    public abstract int opaque();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setOpaque(int arg0);

    public abstract long cas();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setCas(long arg0);

    public abstract io.netty.buffer.ByteBuf key();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setKey(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.buffer.ByteBuf extras();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setExtras(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage retain();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage retain(int arg0);

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage touch();

    public abstract io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage touch(java.lang.Object arg0);

}
