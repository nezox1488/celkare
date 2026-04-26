package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksCmdStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum SocksCmdStatus extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socks.SocksCmdStatus SUCCESS;
    public static final io.netty.handler.codec.socks.SocksCmdStatus FAILURE;
    public static final io.netty.handler.codec.socks.SocksCmdStatus FORBIDDEN;
    public static final io.netty.handler.codec.socks.SocksCmdStatus NETWORK_UNREACHABLE;
    public static final io.netty.handler.codec.socks.SocksCmdStatus HOST_UNREACHABLE;
    public static final io.netty.handler.codec.socks.SocksCmdStatus REFUSED;
    public static final io.netty.handler.codec.socks.SocksCmdStatus TTL_EXPIRED;
    public static final io.netty.handler.codec.socks.SocksCmdStatus COMMAND_NOT_SUPPORTED;
    public static final io.netty.handler.codec.socks.SocksCmdStatus ADDRESS_NOT_SUPPORTED;
    public static final io.netty.handler.codec.socks.SocksCmdStatus UNASSIGNED;
    private final byte config6;
    private static final io.netty.handler.codec.socks.SocksCmdStatus[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.socks.SocksCmdStatus[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.socks.SocksCmdStatus;.clone
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdStatus.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.socks.SocksCmdStatus valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SocksCmdStatus(java.lang.String arg0, int arg1, byte arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdStatus.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.socks.SocksCmdStatus fromByte(byte arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.socks.SocksCmdStatus.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.socks.SocksCmdStatus valueOf(byte arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.socks.SocksCmdStatus.values
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdStatus.b, io.netty.handler.codec.socks.SocksCmdStatus.UNASSIGNED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdStatus.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
