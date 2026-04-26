package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyGoAwayFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyGoAwayFrame implements io.netty.handler.codec.spdy.SpdyFrame {

    // ========== МЕТОДЫ ==========

    public abstract int lastGoodStreamId();

    public abstract io.netty.handler.codec.spdy.SpdyGoAwayFrame setLastGoodStreamId(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdySessionStatus status();

    public abstract io.netty.handler.codec.spdy.SpdyGoAwayFrame setStatus(io.netty.handler.codec.spdy.SpdySessionStatus arg0);

}
