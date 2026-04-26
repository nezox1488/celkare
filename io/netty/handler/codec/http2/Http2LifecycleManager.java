package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2LifecycleManager.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2LifecycleManager {

    // ========== МЕТОДЫ ==========

    public abstract void closeStreamLocal(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.ChannelFuture arg1);

    public abstract void closeStreamRemote(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.ChannelFuture arg1);

    public abstract void closeStream(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.ChannelFuture arg1);

    public abstract io.netty.channel.ChannelFuture resetStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3);

    public abstract io.netty.channel.ChannelFuture goAway(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelPromise arg4);

    public abstract void onError(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, java.lang.Throwable arg2);

}
