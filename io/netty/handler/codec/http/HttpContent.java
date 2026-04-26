package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpContent implements io.netty.handler.codec.http.HttpObject, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.HttpContent copy();

    public abstract io.netty.handler.codec.http.HttpContent duplicate();

    public abstract io.netty.handler.codec.http.HttpContent retainedDuplicate();

    public abstract io.netty.handler.codec.http.HttpContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.HttpContent retain();

    public abstract io.netty.handler.codec.http.HttpContent retain(int arg0);

    public abstract io.netty.handler.codec.http.HttpContent touch();

    public abstract io.netty.handler.codec.http.HttpContent touch(java.lang.Object arg0);

}
