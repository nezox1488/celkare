package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamByteDistributor$StreamState.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface StreamByteDistributor$StreamState {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http2.Http2Stream stream();

    public abstract long pendingBytes();

    public abstract boolean hasFrame();

    public abstract int windowSize();

}
