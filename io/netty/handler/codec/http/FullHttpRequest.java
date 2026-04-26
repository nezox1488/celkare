package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/FullHttpRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FullHttpRequest implements io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.FullHttpRequest copy();

    public abstract io.netty.handler.codec.http.FullHttpRequest duplicate();

    public abstract io.netty.handler.codec.http.FullHttpRequest retainedDuplicate();

    public abstract io.netty.handler.codec.http.FullHttpRequest replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.FullHttpRequest retain(int arg0);

    public abstract io.netty.handler.codec.http.FullHttpRequest retain();

    public abstract io.netty.handler.codec.http.FullHttpRequest touch();

    public abstract io.netty.handler.codec.http.FullHttpRequest touch(java.lang.Object arg0);

    public abstract io.netty.handler.codec.http.FullHttpRequest setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0);

    public abstract io.netty.handler.codec.http.FullHttpRequest setMethod(io.netty.handler.codec.http.HttpMethod arg0);

    public abstract io.netty.handler.codec.http.FullHttpRequest setUri(java.lang.String arg0);

}
