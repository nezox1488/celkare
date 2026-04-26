package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRequest implements io.netty.handler.codec.http.HttpMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.HttpMethod getMethod();

    public abstract io.netty.handler.codec.http.HttpMethod method();

    public abstract io.netty.handler.codec.http.HttpRequest setMethod(io.netty.handler.codec.http.HttpMethod arg0);

    public abstract java.lang.String getUri();

    public abstract java.lang.String uri();

    public abstract io.netty.handler.codec.http.HttpRequest setUri(java.lang.String arg0);

    public abstract io.netty.handler.codec.http.HttpRequest setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0);

}
