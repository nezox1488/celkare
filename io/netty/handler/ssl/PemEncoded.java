package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/PemEncoded.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract interface PemEncoded implements io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract boolean isSensitive();

    public abstract io.netty.handler.ssl.PemEncoded copy();

    public abstract io.netty.handler.ssl.PemEncoded duplicate();

    public abstract io.netty.handler.ssl.PemEncoded retainedDuplicate();

    public abstract io.netty.handler.ssl.PemEncoded replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.ssl.PemEncoded retain();

    public abstract io.netty.handler.ssl.PemEncoded retain(int arg0);

    public abstract io.netty.handler.ssl.PemEncoded touch();

    public abstract io.netty.handler.ssl.PemEncoded touch(java.lang.Object arg0);

}
