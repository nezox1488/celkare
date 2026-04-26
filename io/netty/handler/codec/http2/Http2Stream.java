package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Stream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2Stream {

    // ========== МЕТОДЫ ==========

    public abstract int method10();

    public abstract io.netty.handler.codec.http2.Http2Stream$State state();

    public abstract io.netty.handler.codec.http2.Http2Stream open(boolean arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.handler.codec.http2.Http2Stream close();

    public abstract io.netty.handler.codec.http2.Http2Stream closeLocalSide();

    public abstract io.netty.handler.codec.http2.Http2Stream closeRemoteSide();

    public abstract boolean isResetSent();

    public abstract io.netty.handler.codec.http2.Http2Stream resetSent();

    public abstract java.lang.Object setProperty(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0, java.lang.Object arg1);

    public abstract java.lang.Object getProperty(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0);

    public abstract java.lang.Object removeProperty(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0);

    public abstract io.netty.handler.codec.http2.Http2Stream headersSent(boolean arg0);

    public abstract boolean isHeadersSent();

    public abstract boolean isTrailersSent();

    public abstract io.netty.handler.codec.http2.Http2Stream headersReceived(boolean arg0);

    public abstract boolean isHeadersReceived();

    public abstract boolean isTrailersReceived();

    public abstract io.netty.handler.codec.http2.Http2Stream pushPromiseSent();

    public abstract boolean isPushPromiseSent();

}
