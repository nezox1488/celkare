package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpMessage implements io.netty.handler.codec.http.HttpObject {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.HttpVersion getProtocolVersion();

    public abstract io.netty.handler.codec.http.HttpVersion protocolVersion();

    public abstract io.netty.handler.codec.http.HttpMessage setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0);

    public abstract io.netty.handler.codec.http.HttpHeaders headers();

}
