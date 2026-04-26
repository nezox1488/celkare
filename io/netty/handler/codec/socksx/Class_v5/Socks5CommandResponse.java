package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5CommandResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Socks5CommandResponse implements io.netty.handler.codec.socksx.v5.Socks5Message {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.socksx.v5.Socks5CommandStatus status();

    public abstract io.netty.handler.codec.socksx.v5.Socks5AddressType bndAddrType();

    public abstract java.lang.String bndAddr();

    public abstract int bndPort();

}
