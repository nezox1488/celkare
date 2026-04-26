package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2HeadersFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2HeadersFrame implements io.netty.handler.codec.http2.Http2StreamFrame {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http2.Http2Headers headers();

    public abstract int padding();

    public abstract boolean isEndStream();

}
