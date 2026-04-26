package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxyProxiedProtocol$TransportProtocol.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum HAProxyProxiedProtocol$TransportProtocol extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol UNSPEC;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol STREAM;
    public static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol DGRAM;
    private static final byte TRANSPORT_MASK = 15;
    private final byte transportByte;
    private static final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol;.clone
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HAProxyProxiedProtocol$TransportProtocol(java.lang.String arg0, int arg1, byte arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol.transportByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol valueOf(byte arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "unknown transport protocol: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol.STREAM, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol.UNSPEC, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol.DGRAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$TransportProtocol.transportByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
