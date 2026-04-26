package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2UnknownFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2UnknownFrame implements io.netty.handler.codec.http2.Http2Frame, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http2.Http2FrameStream stream();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0);

    public abstract byte frameType();

    public abstract io.netty.handler.codec.http2.Http2Flags flags();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame copy();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame duplicate();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame retainedDuplicate();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame retain();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame retain(int arg0);

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame touch();

    public abstract io.netty.handler.codec.http2.Http2UnknownFrame touch(java.lang.Object arg0);

}
