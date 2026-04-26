package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksInitResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocksInitResponse extends io.netty.handler.codec.socks.SocksResponse {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socks.SocksAuthScheme authScheme;

    // ========== МЕТОДЫ ==========

    public SocksInitResponse(io.netty.handler.codec.socks.SocksAuthScheme arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "authScheme"
        // Вызовы методов: io.netty.handler.codec.socks.SocksResponse.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksResponseType.INIT, io.netty.handler.codec.socks.SocksInitResponse.authScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socks.SocksAuthScheme authScheme() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksInitResponse.authScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.socks.SocksInitResponse.protocolVersion, io.netty.handler.codec.socks.SocksProtocolVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socks.SocksAuthScheme.byteValue
        // Доступ к полям: io.netty.handler.codec.socks.SocksInitResponse.authScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
