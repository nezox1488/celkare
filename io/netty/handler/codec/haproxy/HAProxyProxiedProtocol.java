package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxyProxiedProtocol.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum HAProxyProxiedProtocol extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol UNKNOWN;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol TCP4;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol TCP6;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol UDP4;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol UDP6;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol UNIX_STREAM;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol UNIX_DGRAM;
    private final byte byteValue;
    private final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily addressFamily;
    private final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol transportProtocol;
    private static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.haproxy.HAProxyProxiedProtocol[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.haproxy.HAProxyProxiedProtocol;.clone
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.haproxy.HAProxyProxiedProtocol valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HAProxyProxiedProtocol(java.lang.String arg0, int arg1, byte arg2, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily arg3, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.byteValue, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.addressFamily, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.transportProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.haproxy.HAProxyProxiedProtocol valueOf(byte arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "unknown transport protocol + a..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.TCP4, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.TCP6, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.UNKNOWN, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.UDP4, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.UDP6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily addressFamily() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.addressFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol transportProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.transportProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
