package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaders.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyHeaders implements io.netty.handler.codec.Headers {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getAsString(java.lang.CharSequence arg0);

    public abstract java.util.List getAllAsString(java.lang.CharSequence arg0);

    public abstract java.util.Iterator iteratorAsString();

    public abstract boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1, boolean arg2);

}
