package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/FullHttpResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FullHttpResponse implements io.netty.handler.codec.http.HttpResponse, io.netty.handler.codec.http.FullHttpMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.FullHttpResponse copy();

    public abstract io.netty.handler.codec.http.FullHttpResponse duplicate();

    public abstract io.netty.handler.codec.http.FullHttpResponse retainedDuplicate();

    public abstract io.netty.handler.codec.http.FullHttpResponse replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.FullHttpResponse retain(int arg0);

    public abstract io.netty.handler.codec.http.FullHttpResponse retain();

    public abstract io.netty.handler.codec.http.FullHttpResponse touch();

    public abstract io.netty.handler.codec.http.FullHttpResponse touch(java.lang.Object arg0);

    public abstract io.netty.handler.codec.http.FullHttpResponse setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0);

    public abstract io.netty.handler.codec.http.FullHttpResponse setStatus(io.netty.handler.codec.http.HttpResponseStatus arg0);

}
