package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufHolder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ByteBufHolder implements io.netty.util.ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.buffer.ByteBuf content();

    public abstract io.netty.buffer.ByteBufHolder copy();

    public abstract io.netty.buffer.ByteBufHolder duplicate();

    public abstract io.netty.buffer.ByteBufHolder retainedDuplicate();

    public abstract io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.buffer.ByteBufHolder retain();

    public abstract io.netty.buffer.ByteBufHolder retain(int arg0);

    public abstract io.netty.buffer.ByteBufHolder touch();

    public abstract io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0);

}
