package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2HeadersDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2HeadersDecoder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http2.Http2Headers decodeHeaders(int arg0, io.netty.buffer.ByteBuf arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.handler.codec.http2.Http2HeadersDecoder$Configuration configuration();

}
