package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/LastStompContentSubframe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LastStompContentSubframe implements io.netty.handler.codec.stomp.StompContentSubframe {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.stomp.LastStompContentSubframe EMPTY_LAST_CONTENT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe copy();

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe duplicate();

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe retainedDuplicate();

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe retain();

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe retain(int arg0);

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe touch();

    public abstract io.netty.handler.codec.stomp.LastStompContentSubframe touch(java.lang.Object arg0);

}
