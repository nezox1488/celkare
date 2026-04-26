package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksAuthRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocksAuthRequest extends io.netty.handler.codec.socks.SocksRequest {

    // ========== ПОЛЯ ==========
    private static final java.nio.charset.CharsetEncoder asciiEncoder;
    private static final io.netty.handler.codec.socks.SocksSubnegotiationVersion SUBNEGOTIATION_VERSION;
    private final java.lang.String username;
    private final java.lang.String password;

    // ========== МЕТОДЫ ==========

    public SocksAuthRequest(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 79
        // Строковые константы: "username", "username", "username: " и еще 4
        // Вызовы методов: io.netty.handler.codec.socks.SocksRequest.<init>, java.lang.NullPointerException.<init>, java.nio.charset.CharsetEncoder.canEncode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksRequestType.AUTH, io.netty.handler.codec.socks.SocksAuthRequest.asciiEncoder, io.netty.handler.codec.socks.SocksAuthRequest.username, io.netty.handler.codec.socks.SocksAuthRequest.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String username() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthRequest.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String password() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthRequest.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.codec.socks.SocksSubnegotiationVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, java.lang.String.length, io.netty.buffer.ByteBuf.writeCharSequence
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthRequest.SUBNEGOTIATION_VERSION, io.netty.handler.codec.socks.SocksAuthRequest.username, io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.socks.SocksAuthRequest.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
