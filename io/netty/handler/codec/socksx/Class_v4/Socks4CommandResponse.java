package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/Socks4CommandResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Socks4CommandResponse implements io.netty.handler.codec.socksx.v4.Socks4Message {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.socksx.v4.Socks4CommandStatus status();

    public abstract java.lang.String dstAddr();

    public abstract int dstPort();

}
