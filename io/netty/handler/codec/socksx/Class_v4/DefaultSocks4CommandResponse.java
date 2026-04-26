package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSocks4CommandResponse extends io.netty.handler.codec.socksx.v4.AbstractSocks4Message implements io.netty.handler.codec.socksx.v4.Socks4CommandResponse {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socksx.v4.Socks4CommandStatus status;
    private final java.lang.String dstAddr;
    private final int dstPort;

    // ========== МЕТОДЫ ==========

    public DefaultSocks4CommandResponse(io.netty.handler.codec.socksx.v4.Socks4CommandStatus arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSocks4CommandResponse(io.netty.handler.codec.socksx.v4.Socks4CommandStatus arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 61
        // Строковые константы: "cmdStatus", "dstAddr: ", " (expected: a valid IPv4 addre..." и еще 2
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.socksx.v4.AbstractSocks4Message.<init>, java.lang.NullPointerException.<init>, io.netty.util.NetUtil.isValidIpV4Address, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.status, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.dstAddr, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.dstPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socksx.v4.Socks4CommandStatus status() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String dstAddr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.dstAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int dstPort() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.dstPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 56
        // Строковые константы: "(decoderResult: ", ", dstAddr: ", "(dstAddr: " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.decoderResult, io.netty.handler.codec.DecoderResult.isSuccess и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
