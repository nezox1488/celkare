package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyRstStreamFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyRstStreamFrame implements io.netty.handler.codec.spdy.SpdyStreamFrame {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.spdy.SpdyStreamStatus status();

    public abstract io.netty.handler.codec.spdy.SpdyRstStreamFrame setStatus(io.netty.handler.codec.spdy.SpdyStreamStatus arg0);

    public abstract io.netty.handler.codec.spdy.SpdyRstStreamFrame setStreamId(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdyRstStreamFrame setLast(boolean arg0);

}
