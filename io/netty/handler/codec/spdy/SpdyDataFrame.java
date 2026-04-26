package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyDataFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyDataFrame implements io.netty.buffer.ByteBufHolder, io.netty.handler.codec.spdy.SpdyStreamFrame {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame setStreamId(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame setLast(boolean arg0);

    public abstract io.netty.buffer.ByteBuf content();

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame copy();

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame duplicate();

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame retainedDuplicate();

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame retain();

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame retain(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame touch();

    public abstract io.netty.handler.codec.spdy.SpdyDataFrame touch(java.lang.Object arg0);

}
