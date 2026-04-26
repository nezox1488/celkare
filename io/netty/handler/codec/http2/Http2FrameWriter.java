package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2FrameWriter implements io.netty.handler.codec.http2.Http2DataWriter, java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5);

    public abstract io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8);

    public abstract io.netty.channel.ChannelFuture writePriority(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4, io.netty.channel.ChannelPromise arg5);

    public abstract io.netty.channel.ChannelFuture writeRstStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture writeSettings(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1, io.netty.channel.ChannelPromise arg2);

    public abstract io.netty.channel.ChannelFuture writeSettingsAck(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1);

    public abstract io.netty.channel.ChannelFuture writePing(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, long arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture writePushPromise(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4, io.netty.channel.ChannelPromise arg5);

    public abstract io.netty.channel.ChannelFuture writeGoAway(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelPromise arg4);

    public abstract io.netty.channel.ChannelFuture writeWindowUpdate(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture writeFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4, io.netty.channel.ChannelPromise arg5);

    public abstract io.netty.handler.codec.http2.Http2FrameWriter$Configuration configuration();

    public abstract void close();

}
