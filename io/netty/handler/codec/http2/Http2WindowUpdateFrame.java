package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2WindowUpdateFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2WindowUpdateFrame implements io.netty.handler.codec.http2.Http2StreamFrame {

    // ========== МЕТОДЫ ==========

    public abstract int windowSizeIncrement();

}
