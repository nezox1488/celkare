package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultSocks5CommandResponse extends io.netty.handler.codec.socksx.v5.AbstractSocks5Message implements io.netty.handler.codec.socksx.v5.Socks5CommandResponse {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socksx.v5.Socks5CommandStatus status;
    private final io.netty.handler.codec.socksx.v5.Socks5AddressType bndAddrType;
    private final java.lang.String bndAddr;
    private final int bndPort;

    // ========== МЕТОДЫ ==========

    public DefaultSocks5CommandResponse(io.netty.handler.codec.socksx.v5.Socks5CommandStatus arg0, io.netty.handler.codec.socksx.v5.Socks5AddressType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSocks5CommandResponse(io.netty.handler.codec.socksx.v5.Socks5CommandStatus arg0, io.netty.handler.codec.socksx.v5.Socks5AddressType arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 121
        // Строковые константы: "status", "bndAddrType", "bndAddr: " и еще 7
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.socksx.v5.AbstractSocks5Message.<init>, java.lang.NullPointerException.<init>, io.netty.util.NetUtil.isValidIpV4Address, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv4, io.netty.handler.codec.socksx.v5.Socks5AddressType.DOMAIN, io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv6, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.status, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.bndAddrType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socksx.v5.Socks5CommandStatus status() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.socksx.v5.Socks5AddressType bndAddrType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.bndAddrType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String bndAddr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.bndAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int bndPort() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.bndPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "(decoderResult: ", ", status: ", "(status: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandResponse.decoderResult, io.netty.handler.codec.DecoderResult.isSuccess и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
