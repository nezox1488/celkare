package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5AddressDecoder$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Socks5AddressDecoder$1 implements io.netty.handler.codec.socksx.v5.Socks5AddressDecoder {

    // ========== ПОЛЯ ==========
    private static final int IPv6_LEN = 16;

    // ========== МЕТОДЫ ==========

    Socks5AddressDecoder$1() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String decodeAddress(io.netty.handler.codec.socksx.v5.Socks5AddressType arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 79
        // Строковые константы: "unsupported address type: "
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, io.netty.util.NetUtil.intToIpAddress, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.toString и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv4, io.netty.handler.codec.socksx.v5.Socks5AddressType.DOMAIN, io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
