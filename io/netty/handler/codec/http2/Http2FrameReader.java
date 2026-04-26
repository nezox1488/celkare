package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2FrameReader implements java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract void readFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract io.netty.handler.codec.http2.Http2FrameReader$Configuration configuration();

    public abstract void close();

}
