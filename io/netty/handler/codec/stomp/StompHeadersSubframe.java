package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompHeadersSubframe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface StompHeadersSubframe implements io.netty.handler.codec.stomp.StompSubframe {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.stomp.StompCommand command();

    public abstract io.netty.handler.codec.stomp.StompHeaders headers();

}
