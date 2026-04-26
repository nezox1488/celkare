package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/Socks4ClientEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Socks4ClientEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v4.Socks4ClientEncoder INSTANCE;
    private static final byte[] IPv4_DOMAIN_MARKER;

    // ========== МЕТОДЫ ==========

    private Socks4ClientEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.socksx.v4.Socks4CommandRequest arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4CommandRequest.version, io.netty.handler.codec.socksx.SocksVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v4.Socks4CommandRequest.type, io.netty.handler.codec.socksx.v4.Socks4CommandType.byteValue и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ClientEncoder.IPv4_DOMAIN_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4ClientEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
