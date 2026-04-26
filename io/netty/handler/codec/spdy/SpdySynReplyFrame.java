package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySynReplyFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdySynReplyFrame implements io.netty.handler.codec.spdy.SpdyHeadersFrame {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.spdy.SpdySynReplyFrame setStreamId(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdySynReplyFrame setLast(boolean arg0);

    public abstract io.netty.handler.codec.spdy.SpdySynReplyFrame setInvalid();

}
