package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/DefaultSocks5CommandRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultSocks5CommandRequest extends io.netty.handler.codec.socksx.v5.AbstractSocks5Message implements io.netty.handler.codec.socksx.v5.Socks5CommandRequest {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socksx.v5.Socks5CommandType type;
    private final io.netty.handler.codec.socksx.v5.Socks5AddressType dstAddrType;
    private final java.lang.String dstAddr;
    private final int dstPort;

    // ========== МЕТОДЫ ==========

    public DefaultSocks5CommandRequest(io.netty.handler.codec.socksx.v5.Socks5CommandType arg0, io.netty.handler.codec.socksx.v5.Socks5AddressType arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 127
        // Строковые константы: "type", "dstAddrType", "dstAddr" и еще 8
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.socksx.v5.AbstractSocks5Message.<init>, java.lang.NullPointerException.<init>, io.netty.util.NetUtil.isValidIpV4Address, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv4, io.netty.handler.codec.socksx.v5.Socks5AddressType.DOMAIN, io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv6, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.type, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.dstAddrType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socksx.v5.Socks5CommandType type() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.socksx.v5.Socks5AddressType dstAddrType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.dstAddrType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String dstAddr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.dstAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int dstPort() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.dstPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "(decoderResult: ", ", type: ", "(type: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.decoderResult, io.netty.handler.codec.DecoderResult.isSuccess и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
