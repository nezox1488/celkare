package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyWindowUpdateFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyWindowUpdateFrame implements io.netty.handler.codec.spdy.SpdyFrame {

    // ========== МЕТОДЫ ==========

    public abstract int streamId();

    public abstract io.netty.handler.codec.spdy.SpdyWindowUpdateFrame setStreamId(int arg0);

    public abstract int deltaWindowSize();

    public abstract io.netty.handler.codec.spdy.SpdyWindowUpdateFrame setDeltaWindowSize(int arg0);

}
