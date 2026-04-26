package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/InterfaceHttpData.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface InterfaceHttpData implements java.lang.Comparable, io.netty.util.ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType getHttpDataType();

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData retain();

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData retain(int arg0);

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData touch();

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0);

}
