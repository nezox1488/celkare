package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/Socks4ServerEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Socks4ServerEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v4.Socks4ServerEncoder INSTANCE;
    private static final byte[] IPv4_HOSTNAME_ZEROED;

    // ========== МЕТОДЫ ==========

    private Socks4ServerEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.socksx.v4.Socks4CommandResponse arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v4.Socks4CommandResponse.status, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue, io.netty.handler.codec.socksx.v4.Socks4CommandResponse.dstPort, io.netty.buffer.ByteBuf.writeShort
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ServerEncoder.IPv4_HOSTNAME_ZEROED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4ServerEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
