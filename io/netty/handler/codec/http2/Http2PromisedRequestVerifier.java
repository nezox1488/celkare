package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2PromisedRequestVerifier.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2PromisedRequestVerifier {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http2.Http2PromisedRequestVerifier ALWAYS_VERIFY;

    // ========== МЕТОДЫ ==========

    public abstract boolean isAuthoritative(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Headers arg1);

    public abstract boolean isCacheable(io.netty.handler.codec.http2.Http2Headers arg0);

    public abstract boolean isSafe(io.netty.handler.codec.http2.Http2Headers arg0);

}
