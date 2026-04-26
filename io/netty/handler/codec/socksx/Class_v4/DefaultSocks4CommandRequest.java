package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/DefaultSocks4CommandRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSocks4CommandRequest extends io.netty.handler.codec.socksx.v4.AbstractSocks4Message implements io.netty.handler.codec.socksx.v4.Socks4CommandRequest {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socksx.v4.Socks4CommandType type;
    private final java.lang.String dstAddr;
    private final int dstPort;
    private final java.lang.String userId;

    // ========== МЕТОДЫ ==========

    public DefaultSocks4CommandRequest(io.netty.handler.codec.socksx.v4.Socks4CommandType arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 7
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSocks4CommandRequest(io.netty.handler.codec.socksx.v4.Socks4CommandType arg0, java.lang.String arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 61
        // Строковые константы: "type", "dstAddr", "dstPort: " и еще 2
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.socksx.v4.AbstractSocks4Message.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.userId, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.type, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.dstAddr, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.dstPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socksx.v4.Socks4CommandType type() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String dstAddr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.dstAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int dstPort() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.dstPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String userId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.userId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "(decoderResult: ", ", type: ", "(type: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.decoderResult, io.netty.handler.codec.DecoderResult.isSuccess и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
