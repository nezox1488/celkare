package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2RemoteFlowController$FlowControlled.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2RemoteFlowController$FlowControlled {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public abstract void error(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1);

    public abstract void writeComplete();

    public abstract void write(io.netty.channel.ChannelHandlerContext arg0, int arg1);

    public abstract boolean merge(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1);

}
