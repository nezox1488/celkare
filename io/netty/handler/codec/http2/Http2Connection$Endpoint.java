package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Connection$Endpoint.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2Connection$Endpoint {

    // ========== МЕТОДЫ ==========

    public abstract int incrementAndGetNextStreamId();

    public abstract boolean isValidStreamId(int arg0);

    public abstract boolean mayHaveCreatedStream(int arg0);

    public abstract boolean created(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract boolean canOpenStream();

    public abstract io.netty.handler.codec.http2.Http2Stream createStream(int arg0, boolean arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.handler.codec.http2.Http2Stream reservePushStream(int arg0, io.netty.handler.codec.http2.Http2Stream arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract boolean isServer();

    public abstract void allowPushTo(boolean arg0);

    public abstract boolean allowPushTo();

    public abstract int numActiveStreams();

    public abstract int maxActiveStreams();

    public abstract void maxActiveStreams(int arg0);

    public abstract int lastStreamCreated();

    public abstract int lastStreamKnownByPeer();

    public abstract io.netty.handler.codec.http2.Http2FlowController flowController();

    public abstract void flowController(io.netty.handler.codec.http2.Http2FlowController arg0);

    public abstract io.netty.handler.codec.http2.Http2Connection$Endpoint opposite();

}
