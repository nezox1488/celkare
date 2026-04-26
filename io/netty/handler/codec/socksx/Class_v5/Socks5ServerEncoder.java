package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5ServerEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5ServerEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v5.Socks5ServerEncoder DEFAULT;
    private final io.netty.handler.codec.socksx.v5.Socks5AddressEncoder addressEncoder;

    // ========== МЕТОДЫ ==========

    protected Socks5ServerEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressEncoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks5ServerEncoder(io.netty.handler.codec.socksx.v5.Socks5AddressEncoder arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "addressEncoder"
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.addressEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.handler.codec.socksx.v5.Socks5AddressEncoder addressEncoder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.addressEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.socksx.v5.Socks5Message arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 43
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.encodeAuthMethodResponse, io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.encodePasswordAuthResponse, io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.encodeCommandResponse, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodeAuthMethodResponse(io.netty.handler.codec.socksx.v5.Socks5InitialResponse arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5InitialResponse.version, io.netty.handler.codec.socksx.SocksVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v5.Socks5InitialResponse.authMethod, io.netty.handler.codec.socksx.v5.Socks5AuthMethod.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodePasswordAuthResponse(io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse.status, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeCommandResponse(io.netty.handler.codec.socksx.v5.Socks5CommandResponse arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandResponse.version, io.netty.handler.codec.socksx.SocksVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socksx.v5.Socks5CommandResponse.status, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.addressEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
