package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/LastHttpContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LastHttpContent implements io.netty.handler.codec.http.HttpContent {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.LastHttpContent EMPTY_LAST_CONTENT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.HttpHeaders trailingHeaders();

    public abstract io.netty.handler.codec.http.LastHttpContent copy();

    public abstract io.netty.handler.codec.http.LastHttpContent duplicate();

    public abstract io.netty.handler.codec.http.LastHttpContent retainedDuplicate();

    public abstract io.netty.handler.codec.http.LastHttpContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.LastHttpContent retain(int arg0);

    public abstract io.netty.handler.codec.http.LastHttpContent retain();

    public abstract io.netty.handler.codec.http.LastHttpContent touch();

    public abstract io.netty.handler.codec.http.LastHttpContent touch(java.lang.Object arg0);

}
