package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksAuthResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocksAuthResponse extends io.netty.handler.codec.socks.SocksResponse {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.socks.SocksSubnegotiationVersion SUBNEGOTIATION_VERSION;
    private final io.netty.handler.codec.socks.SocksAuthStatus authStatus;

    // ========== МЕТОДЫ ==========

    public SocksAuthResponse(io.netty.handler.codec.socks.SocksAuthStatus arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "authStatus"
        // Вызовы методов: io.netty.handler.codec.socks.SocksResponse.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksResponseType.AUTH, io.netty.handler.codec.socks.SocksAuthResponse.authStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socks.SocksAuthStatus authStatus() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthResponse.authStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.socks.SocksSubnegotiationVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socks.SocksAuthStatus.byteValue
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthResponse.SUBNEGOTIATION_VERSION, io.netty.handler.codec.socks.SocksAuthResponse.authStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
