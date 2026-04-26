package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpDataFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpDataFactory {

    // ========== МЕТОДЫ ==========

    public abstract void setMaxLimit(long arg0);

    public abstract io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1);

    public abstract io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1, long arg2);

    public abstract io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1, java.lang.String arg2);

    public abstract io.netty.handler.codec.http.multipart.FileUpload createFileUpload(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.nio.charset.Charset arg5, long arg6);

    public abstract void removeHttpDataFromClean(io.netty.handler.codec.http.HttpRequest arg0, io.netty.handler.codec.http.multipart.InterfaceHttpData arg1);

    public abstract void cleanRequestHttpData(io.netty.handler.codec.http.HttpRequest arg0);

    public abstract void cleanAllHttpData();

    public abstract void cleanRequestHttpDatas(io.netty.handler.codec.http.HttpRequest arg0);

    public abstract void cleanAllHttpDatas();

}
