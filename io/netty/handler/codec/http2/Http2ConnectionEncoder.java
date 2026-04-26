package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ConnectionEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2ConnectionEncoder implements io.netty.handler.codec.http2.Http2FrameWriter {

    // ========== МЕТОДЫ ==========

    public abstract void lifecycleManager(io.netty.handler.codec.http2.Http2LifecycleManager arg0);

    public abstract io.netty.handler.codec.http2.Http2Connection connection();

    public abstract io.netty.handler.codec.http2.Http2RemoteFlowController flowController();

    public abstract io.netty.handler.codec.http2.Http2FrameWriter frameWriter();

    public abstract io.netty.handler.codec.http2.Http2Settings pollSentSettings();

    public abstract void remoteSettings(io.netty.handler.codec.http2.Http2Settings arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.channel.ChannelFuture writeFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4, io.netty.channel.ChannelPromise arg5);

}
