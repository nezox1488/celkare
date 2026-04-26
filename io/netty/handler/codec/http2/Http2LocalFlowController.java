package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2LocalFlowController.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2LocalFlowController implements io.netty.handler.codec.http2.Http2FlowController {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http2.Http2LocalFlowController frameWriter(io.netty.handler.codec.http2.Http2FrameWriter arg0);

    public abstract void receiveFlowControlledFrame(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.buffer.ByteBuf arg1, int arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract boolean consumeBytes(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract int unconsumedBytes(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract int initialWindowSize(io.netty.handler.codec.http2.Http2Stream arg0);

}
