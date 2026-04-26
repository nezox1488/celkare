package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/FullHttpMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FullHttpMessage implements io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.LastHttpContent {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.FullHttpMessage copy();

    public abstract io.netty.handler.codec.http.FullHttpMessage duplicate();

    public abstract io.netty.handler.codec.http.FullHttpMessage retainedDuplicate();

    public abstract io.netty.handler.codec.http.FullHttpMessage replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.FullHttpMessage retain(int arg0);

    public abstract io.netty.handler.codec.http.FullHttpMessage retain();

    public abstract io.netty.handler.codec.http.FullHttpMessage touch();

    public abstract io.netty.handler.codec.http.FullHttpMessage touch(java.lang.Object arg0);

}
