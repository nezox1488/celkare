package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompContentSubframe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface StompContentSubframe implements io.netty.buffer.ByteBufHolder, io.netty.handler.codec.stomp.StompSubframe {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.stomp.StompContentSubframe copy();

    public abstract io.netty.handler.codec.stomp.StompContentSubframe duplicate();

    public abstract io.netty.handler.codec.stomp.StompContentSubframe retainedDuplicate();

    public abstract io.netty.handler.codec.stomp.StompContentSubframe replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.stomp.StompContentSubframe retain();

    public abstract io.netty.handler.codec.stomp.StompContentSubframe retain(int arg0);

    public abstract io.netty.handler.codec.stomp.StompContentSubframe touch();

    public abstract io.netty.handler.codec.stomp.StompContentSubframe touch(java.lang.Object arg0);

}
