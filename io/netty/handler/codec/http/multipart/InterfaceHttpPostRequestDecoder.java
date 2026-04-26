package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/InterfaceHttpPostRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface InterfaceHttpPostRequestDecoder {

    // ========== МЕТОДЫ ==========

    public abstract boolean isMultipart();

    public abstract void setDiscardThreshold(int arg0);

    public abstract int getDiscardThreshold();

    public abstract java.util.List getBodyHttpDatas();

    public abstract java.util.List getBodyHttpDatas(java.lang.String arg0);

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData getBodyHttpData(java.lang.String arg0);

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder offer(io.netty.handler.codec.http.HttpContent arg0);

    public abstract boolean hasNext();

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData next();

    public abstract io.netty.handler.codec.http.multipart.InterfaceHttpData currentPartialHttpData();

    public abstract void destroy();

    public abstract void cleanFiles();

    public abstract void removeHttpDataFromClean(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0);

}
