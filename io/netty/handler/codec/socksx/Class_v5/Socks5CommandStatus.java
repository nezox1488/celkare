package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5CommandStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5CommandStatus implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus SUCCESS;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus FAILURE;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus FORBIDDEN;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus NETWORK_UNREACHABLE;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus HOST_UNREACHABLE;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus CONNECTION_REFUSED;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus TTL_EXPIRED;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus COMMAND_UNSUPPORTED;
    public static final io.netty.handler.codec.socksx.v5.Socks5CommandStatus ADDRESS_UNSUPPORTED;
    private final byte byteValue;
    private final java.lang.String name;
    private java.lang.String text;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.socksx.v5.Socks5CommandStatus valueOf(byte arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.SUCCESS, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.FAILURE, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.FORBIDDEN, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.NETWORK_UNREACHABLE, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.HOST_UNREACHABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Socks5CommandStatus(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "UNKNOWN"
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks5CommandStatus(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "name"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSuccess() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.socksx.v5.Socks5CommandStatus arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.text, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.name, io.netty.handler.codec.socksx.v5.Socks5CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandStatus.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
