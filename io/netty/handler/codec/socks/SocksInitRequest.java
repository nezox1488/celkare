package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksInitRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocksInitRequest extends io.netty.handler.codec.socks.SocksRequest {

    // ========== ПОЛЯ ==========
    private final java.util.List authSchemes;

    // ========== МЕТОДЫ ==========

    public SocksInitRequest(java.util.List arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "authSchemes"
        // Вызовы методов: io.netty.handler.codec.socks.SocksRequest.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksRequestType.INIT, io.netty.handler.codec.socks.SocksInitRequest.authSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List authSchemes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: io.netty.handler.codec.socks.SocksInitRequest.authSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.handler.codec.socks.SocksInitRequest.protocolVersion, io.netty.handler.codec.socks.SocksProtocolVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, java.util.List.size, java.util.List.iterator
        // Доступ к полям: io.netty.handler.codec.socks.SocksInitRequest.authSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
