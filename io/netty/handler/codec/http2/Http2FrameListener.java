package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2FrameListener {

    // ========== МЕТОДЫ ==========

    public abstract int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onPriorityRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onRstStreamRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onSettingsAckRead(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onSettingsRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onPingRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onPingAckRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onPushPromiseRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onGoAwayRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onWindowUpdateRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void onUnknownFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4) throws io.netty.handler.codec.http2.Http2Exception;

}
