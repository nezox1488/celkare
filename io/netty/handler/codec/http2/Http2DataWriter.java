package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2DataWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2DataWriter {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5);

}
