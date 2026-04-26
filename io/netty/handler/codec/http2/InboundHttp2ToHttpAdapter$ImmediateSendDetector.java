package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/InboundHttp2ToHttpAdapter$ImmediateSendDetector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract interface InboundHttp2ToHttpAdapter$ImmediateSendDetector {

    // ========== МЕТОДЫ ==========

    public abstract boolean mustSendImmediately(io.netty.handler.codec.http.FullHttpMessage arg0);

    public abstract io.netty.handler.codec.http.FullHttpMessage copyIfNeeded(io.netty.handler.codec.http.FullHttpMessage arg0);

}
