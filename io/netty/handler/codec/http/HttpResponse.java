package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpResponse implements io.netty.handler.codec.http.HttpMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.HttpResponseStatus getStatus();

    public abstract io.netty.handler.codec.http.HttpResponseStatus status();

    public abstract io.netty.handler.codec.http.HttpResponse setStatus(io.netty.handler.codec.http.HttpResponseStatus arg0);

    public abstract io.netty.handler.codec.http.HttpResponse setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0);

}
