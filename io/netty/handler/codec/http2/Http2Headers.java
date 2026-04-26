package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Headers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2Headers implements io.netty.handler.codec.Headers {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Iterator iterator();

    public abstract java.util.Iterator valueIterator(java.lang.CharSequence arg0);

    public abstract io.netty.handler.codec.http2.Http2Headers method(java.lang.CharSequence arg0);

    public abstract io.netty.handler.codec.http2.Http2Headers scheme(java.lang.CharSequence arg0);

    public abstract io.netty.handler.codec.http2.Http2Headers authority(java.lang.CharSequence arg0);

    public abstract io.netty.handler.codec.http2.Http2Headers path(java.lang.CharSequence arg0);

    public abstract io.netty.handler.codec.http2.Http2Headers status(java.lang.CharSequence arg0);

    public abstract java.lang.CharSequence method();

    public abstract java.lang.CharSequence scheme();

    public abstract java.lang.CharSequence authority();

    public abstract java.lang.CharSequence path();

    public abstract java.lang.CharSequence status();

    public abstract boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1, boolean arg2);

}
