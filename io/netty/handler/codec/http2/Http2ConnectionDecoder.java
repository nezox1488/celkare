package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ConnectionDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2ConnectionDecoder implements java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract void lifecycleManager(io.netty.handler.codec.http2.Http2LifecycleManager arg0);

    public abstract io.netty.handler.codec.http2.Http2Connection connection();

    public abstract io.netty.handler.codec.http2.Http2LocalFlowController flowController();

    public abstract void frameListener(io.netty.handler.codec.http2.Http2FrameListener arg0);

    public abstract io.netty.handler.codec.http2.Http2FrameListener frameListener();

    public abstract void decodeFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.handler.codec.http2.Http2Settings localSettings();

    public abstract boolean prefaceReceived();

    public abstract void close();

}
