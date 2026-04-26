package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5CommandRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Socks5CommandRequest implements io.netty.handler.codec.socksx.v5.Socks5Message {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.socksx.v5.Socks5CommandType type();

    public abstract io.netty.handler.codec.socksx.v5.Socks5AddressType dstAddrType();

    public abstract java.lang.String dstAddr();

    public abstract int dstPort();

}
