package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySynStreamFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdySynStreamFrame implements io.netty.handler.codec.spdy.SpdyHeadersFrame {

    // ========== МЕТОДЫ ==========

    public abstract int associatedStreamId();

    public abstract io.netty.handler.codec.spdy.SpdySynStreamFrame setAssociatedStreamId(int arg0);

    public abstract byte priority();

    public abstract io.netty.handler.codec.spdy.SpdySynStreamFrame setPriority(byte arg0);

    public abstract boolean isUnidirectional();

    public abstract io.netty.handler.codec.spdy.SpdySynStreamFrame setUnidirectional(boolean arg0);

    public abstract io.netty.handler.codec.spdy.SpdySynStreamFrame setStreamId(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdySynStreamFrame setLast(boolean arg0);

    public abstract io.netty.handler.codec.spdy.SpdySynStreamFrame setInvalid();

}
