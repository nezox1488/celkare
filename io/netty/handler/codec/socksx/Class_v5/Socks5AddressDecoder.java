package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5AddressDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Socks5AddressDecoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v5.Socks5AddressDecoder DEFAULT;

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String decodeAddress(io.netty.handler.codec.socksx.v5.Socks5AddressType arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception;

}
