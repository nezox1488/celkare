package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeadersFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyHeadersFrame implements io.netty.handler.codec.spdy.SpdyStreamFrame {

    // ========== МЕТОДЫ ==========

    public abstract boolean isInvalid();

    public abstract io.netty.handler.codec.spdy.SpdyHeadersFrame setInvalid();

    public abstract boolean isTruncated();

    public abstract io.netty.handler.codec.spdy.SpdyHeadersFrame setTruncated();

    public abstract io.netty.handler.codec.spdy.SpdyHeaders headers();

    public abstract io.netty.handler.codec.spdy.SpdyHeadersFrame setStreamId(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdyHeadersFrame setLast(boolean arg0);

}
