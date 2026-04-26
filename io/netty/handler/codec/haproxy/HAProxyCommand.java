package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxyCommand.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum HAProxyCommand extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.haproxy.HAProxyCommand LOCAL;
    public static final io.netty.handler.codec.haproxy.HAProxyCommand PROXY;
    private static final byte COMMAND_MASK = 15;
    private final byte byteValue;
    private static final io.netty.handler.codec.haproxy.HAProxyCommand[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.haproxy.HAProxyCommand[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.haproxy.HAProxyCommand;.clone
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyCommand.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.haproxy.HAProxyCommand valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HAProxyCommand(java.lang.String arg0, int arg1, byte arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyCommand.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.haproxy.HAProxyCommand valueOf(byte arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "unknown command: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyCommand.PROXY, io.netty.handler.codec.haproxy.HAProxyCommand.LOCAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyCommand.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
