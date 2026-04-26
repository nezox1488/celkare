package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5ClientEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5ClientEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v5.Socks5ClientEncoder DEFAULT;
    private final io.netty.handler.codec.socksx.v5.Socks5AddressEncoder addressEncoder;

    // ========== МЕТОДЫ ==========

    protected Socks5ClientEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressEncoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks5ClientEncoder(io.netty.handler.codec.socksx.v5.Socks5AddressEncoder arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "addressEncoder"
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.addressEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.handler.codec.socksx.v5.Socks5AddressEncoder addressEncoder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.addressEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.socksx.v5.Socks5Message arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 43
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.encodeAuthMethodRequest, io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.encodePasswordAuthRequest, io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.encodeCommandRequest, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodeAuthMethodRequest(io.netty.handler.codec.socksx.v5.Socks5InitialRequest arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5InitialRequest.version, io.netty.handler.codec.socksx.SocksVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v5.Socks5InitialRequest.authMethods, java.util.List.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodePasswordAuthRequest(io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequest arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequest.username, java.lang.String.length, io.netty.buffer.ByteBufUtil.writeAscii, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequest.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeCommandRequest(io.netty.handler.codec.socksx.v5.Socks5CommandRequest arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandRequest.version, io.netty.handler.codec.socksx.SocksVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v5.Socks5CommandRequest.type, io.netty.handler.codec.socksx.v5.Socks5CommandType.byteValue
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.addressEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
