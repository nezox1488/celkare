package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SocksMessage {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socks.SocksMessageType type;
    private final io.netty.handler.codec.socks.SocksProtocolVersion protocolVersion;

    // ========== МЕТОДЫ ==========

    protected SocksMessage(io.netty.handler.codec.socks.SocksMessageType arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "type"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksProtocolVersion.SOCKS5, io.netty.handler.codec.socks.SocksMessage.protocolVersion, io.netty.handler.codec.socks.SocksMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socks.SocksMessageType type() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.socks.SocksProtocolVersion protocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksMessage.protocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0);

}
