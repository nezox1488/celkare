package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamByteDistributor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface StreamByteDistributor {

    // ========== МЕТОДЫ ==========

    public abstract void updateStreamableBytes(io.netty.handler.codec.http2.StreamByteDistributor$StreamState arg0);

    public abstract void updateDependencyTree(int arg0, int arg1, short arg2, boolean arg3);

    public abstract boolean distribute(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1) throws io.netty.handler.codec.http2.Http2Exception;

}
