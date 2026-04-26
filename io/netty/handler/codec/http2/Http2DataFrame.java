package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2DataFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2DataFrame implements io.netty.handler.codec.http2.Http2StreamFrame, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract int padding();

    public abstract io.netty.buffer.ByteBuf content();

    public abstract int initialFlowControlledBytes();

    public abstract boolean isEndStream();

    public abstract io.netty.handler.codec.http2.Http2DataFrame copy();

    public abstract io.netty.handler.codec.http2.Http2DataFrame duplicate();

    public abstract io.netty.handler.codec.http2.Http2DataFrame retainedDuplicate();

    public abstract io.netty.handler.codec.http2.Http2DataFrame replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http2.Http2DataFrame retain();

    public abstract io.netty.handler.codec.http2.Http2DataFrame retain(int arg0);

    public abstract io.netty.handler.codec.http2.Http2DataFrame touch();

    public abstract io.netty.handler.codec.http2.Http2DataFrame touch(java.lang.Object arg0);

}
