package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2GoAwayFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2GoAwayFrame implements io.netty.handler.codec.http2.Http2Frame, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract long errorCode();

    public abstract int extraStreamIds();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame setExtraStreamIds(int arg0);

    public abstract int lastStreamId();

    public abstract io.netty.buffer.ByteBuf content();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame copy();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame duplicate();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame retainedDuplicate();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame retain();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame retain(int arg0);

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame touch();

    public abstract io.netty.handler.codec.http2.Http2GoAwayFrame touch(java.lang.Object arg0);

}
