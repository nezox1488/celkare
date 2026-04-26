package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyStreamFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyStreamFrame implements io.netty.handler.codec.spdy.SpdyFrame {

    // ========== МЕТОДЫ ==========

    public abstract int streamId();

    public abstract io.netty.handler.codec.spdy.SpdyStreamFrame setStreamId(int arg0);

    public abstract boolean isLast();

    public abstract io.netty.handler.codec.spdy.SpdyStreamFrame setLast(boolean arg0);

}
