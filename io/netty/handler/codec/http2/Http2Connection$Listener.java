package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Connection$Listener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Http2Connection$Listener {

    // ========== МЕТОДЫ ==========

    public abstract void onStreamAdded(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void onStreamActive(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void onStreamHalfClosed(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void onStreamClosed(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void onStreamRemoved(io.netty.handler.codec.http2.Http2Stream arg0);

    public abstract void onGoAwaySent(int arg0, long arg1, io.netty.buffer.ByteBuf arg2);

    public abstract void onGoAwayReceived(int arg0, long arg1, io.netty.buffer.ByteBuf arg2);

}
