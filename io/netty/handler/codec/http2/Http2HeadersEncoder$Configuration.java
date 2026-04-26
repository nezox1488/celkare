package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2HeadersEncoder$Configuration.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2HeadersEncoder$Configuration {

    // ========== МЕТОДЫ ==========

    public abstract void maxHeaderTableSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract long maxHeaderTableSize();

    public abstract void maxHeaderListSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract long maxHeaderListSize();

}
