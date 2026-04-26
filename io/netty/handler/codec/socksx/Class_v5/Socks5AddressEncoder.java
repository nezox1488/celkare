package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5AddressEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Socks5AddressEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v5.Socks5AddressEncoder DEFAULT;

    // ========== МЕТОДЫ ==========

    public abstract void encodeAddress(io.netty.handler.codec.socksx.v5.Socks5AddressType arg0, java.lang.String arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception;

}
