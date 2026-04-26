package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameSizePolicy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2FrameSizePolicy {

    // ========== МЕТОДЫ ==========

    public abstract void maxFrameSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract int maxFrameSize();

}
