package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FlowController.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2FlowController {

    // ========== МЕТОДЫ ==========

    public abstract void channelHandlerContext(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void initialWindowSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract int initialWindowSize();

    public abstract int windowSize(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void incrementWindowSize(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception;

}
