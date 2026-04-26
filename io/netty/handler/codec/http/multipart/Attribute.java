package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/Attribute.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Attribute implements io.netty.handler.codec.http.multipart.HttpData {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getValue() throws java.io.IOException;

    public abstract void setValue(java.lang.String arg0) throws java.io.IOException;

    public abstract io.netty.handler.codec.http.multipart.Attribute copy();

    public abstract io.netty.handler.codec.http.multipart.Attribute duplicate();

    public abstract io.netty.handler.codec.http.multipart.Attribute retainedDuplicate();

    public abstract io.netty.handler.codec.http.multipart.Attribute replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.multipart.Attribute retain();

    public abstract io.netty.handler.codec.http.multipart.Attribute retain(int arg0);

    public abstract io.netty.handler.codec.http.multipart.Attribute touch();

    public abstract io.netty.handler.codec.http.multipart.Attribute touch(java.lang.Object arg0);

}
