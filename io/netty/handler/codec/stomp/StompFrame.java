package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface StompFrame implements io.netty.handler.codec.stomp.StompHeadersSubframe, io.netty.handler.codec.stomp.LastStompContentSubframe {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.stomp.StompFrame copy();

    public abstract io.netty.handler.codec.stomp.StompFrame duplicate();

    public abstract io.netty.handler.codec.stomp.StompFrame retainedDuplicate();

    public abstract io.netty.handler.codec.stomp.StompFrame replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.stomp.StompFrame retain();

    public abstract io.netty.handler.codec.stomp.StompFrame retain(int arg0);

    public abstract io.netty.handler.codec.stomp.StompFrame touch();

    public abstract io.netty.handler.codec.stomp.StompFrame touch(java.lang.Object arg0);

}
