package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsOpCode.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DnsOpCode implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.dns.DnsOpCode QUERY;
    public static final io.netty.handler.codec.dns.DnsOpCode IQUERY;
    public static final io.netty.handler.codec.dns.DnsOpCode STATUS;
    public static final io.netty.handler.codec.dns.DnsOpCode NOTIFY;
    public static final io.netty.handler.codec.dns.DnsOpCode UPDATE;
    private final byte byteValue;
    private final java.lang.String name;
    private java.lang.String text;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.dns.DnsOpCode valueOf(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.dns.DnsOpCode.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.QUERY, io.netty.handler.codec.dns.DnsOpCode.IQUERY, io.netty.handler.codec.dns.DnsOpCode.STATUS, io.netty.handler.codec.dns.DnsOpCode.NOTIFY, io.netty.handler.codec.dns.DnsOpCode.UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DnsOpCode(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "UNKNOWN"
        // Вызовы методов: io.netty.handler.codec.dns.DnsOpCode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsOpCode(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "name"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.byteValue, io.netty.handler.codec.dns.DnsOpCode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.text, io.netty.handler.codec.dns.DnsOpCode.name, io.netty.handler.codec.dns.DnsOpCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DnsOpCode.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
