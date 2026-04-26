package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2HeadersEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2HeadersEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector NEVER_SENSITIVE;
    public static final io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector ALWAYS_SENSITIVE;

    // ========== МЕТОДЫ ==========

    public abstract void encodeHeaders(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.buffer.ByteBuf arg2) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.handler.codec.http2.Http2HeadersEncoder$Configuration configuration();

}
