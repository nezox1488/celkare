package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxyProtocolVersion.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum HAProxyProtocolVersion extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.haproxy.HAProxyProtocolVersion V1;
    public static final io.netty.handler.codec.haproxy.HAProxyProtocolVersion V2;
    private static final byte VERSION_MASK = -16;
    private final byte byteValue;
    private static final io.netty.handler.codec.haproxy.HAProxyProtocolVersion[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.haproxy.HAProxyProtocolVersion[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.haproxy.HAProxyProtocolVersion;.clone
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProtocolVersion.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.haproxy.HAProxyProtocolVersion valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HAProxyProtocolVersion(java.lang.String arg0, int arg1, byte arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProtocolVersion.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.haproxy.HAProxyProtocolVersion valueOf(byte arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "unknown version: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProtocolVersion.V2, io.netty.handler.codec.haproxy.HAProxyProtocolVersion.V1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProtocolVersion.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
