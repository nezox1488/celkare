package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Connection.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2Connection {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.Future close(io.netty.util.concurrent.Promise arg0);

    public abstract io.netty.handler.codec.http2.Http2Connection$PropertyKey newKey();

    public abstract void addListener(io.netty.handler.codec.http2.Http2Connection$Listener arg0);

    public abstract void removeListener(io.netty.handler.codec.http2.Http2Connection$Listener arg0);

    public abstract io.netty.handler.codec.http2.Http2Stream stream(int arg0);

    public abstract boolean streamMayHaveExisted(int arg0);

    public abstract io.netty.handler.codec.http2.Http2Stream connectionStream();

    public abstract int numActiveStreams();

    public abstract io.netty.handler.codec.http2.Http2Stream forEachActiveStream(io.netty.handler.codec.http2.Http2StreamVisitor arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract boolean isServer();

    public abstract io.netty.handler.codec.http2.Http2Connection$Endpoint local();

    public abstract io.netty.handler.codec.http2.Http2Connection$Endpoint remote();

    public abstract boolean goAwayReceived();

    public abstract void goAwayReceived(int arg0, long arg1, io.netty.buffer.ByteBuf arg2);

    public abstract boolean goAwaySent();

    public abstract void goAwaySent(int arg0, long arg1, io.netty.buffer.ByteBuf arg2);

}
