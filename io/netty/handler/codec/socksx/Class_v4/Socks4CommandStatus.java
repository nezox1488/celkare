package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/Socks4CommandStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks4CommandStatus implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socksx.v4.Socks4CommandStatus SUCCESS;
    public static final io.netty.handler.codec.socksx.v4.Socks4CommandStatus REJECTED_OR_FAILED;
    public static final io.netty.handler.codec.socksx.v4.Socks4CommandStatus IDENTD_UNREACHABLE;
    public static final io.netty.handler.codec.socksx.v4.Socks4CommandStatus IDENTD_AUTH_FAILURE;
    private final byte byteValue;
    private final java.lang.String name;
    private java.lang.String text;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.socksx.v4.Socks4CommandStatus valueOf(byte arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.SUCCESS, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.REJECTED_OR_FAILED, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.IDENTD_UNREACHABLE, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.IDENTD_AUTH_FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Socks4CommandStatus(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "UNKNOWN"
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks4CommandStatus(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "name"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSuccess() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.socksx.v4.Socks4CommandStatus arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.text, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.name, io.netty.handler.codec.socksx.v4.Socks4CommandStatus.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
