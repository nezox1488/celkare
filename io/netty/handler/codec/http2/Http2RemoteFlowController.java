package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2RemoteFlowController.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2RemoteFlowController implements io.netty.handler.codec.http2.Http2FlowController {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.ChannelHandlerContext channelHandlerContext();

    public abstract void addFlowControlled(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1);

    public abstract boolean hasFlowControlled(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void writePendingBytes() throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void listener(io.netty.handler.codec.http2.Http2RemoteFlowController$Listener arg0);

    public abstract boolean isWritable(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void channelWritabilityChanged() throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void updateDependencyTree(int arg0, int arg1, short arg2, boolean arg3);

}
