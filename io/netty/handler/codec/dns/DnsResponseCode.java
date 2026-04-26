package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsResponseCode.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DnsResponseCode implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.dns.DnsResponseCode NOERROR;
    public static final io.netty.handler.codec.dns.DnsResponseCode FORMERR;
    public static final io.netty.handler.codec.dns.DnsResponseCode SERVFAIL;
    public static final io.netty.handler.codec.dns.DnsResponseCode NXDOMAIN;
    public static final io.netty.handler.codec.dns.DnsResponseCode NOTIMP;
    public static final io.netty.handler.codec.dns.DnsResponseCode REFUSED;
    public static final io.netty.handler.codec.dns.DnsResponseCode YXDOMAIN;
    public static final io.netty.handler.codec.dns.DnsResponseCode YXRRSET;
    public static final io.netty.handler.codec.dns.DnsResponseCode NXRRSET;
    public static final io.netty.handler.codec.dns.DnsResponseCode NOTAUTH;
    public static final io.netty.handler.codec.dns.DnsResponseCode NOTZONE;
    public static final io.netty.handler.codec.dns.DnsResponseCode BADVERS_OR_BADSIG;
    public static final io.netty.handler.codec.dns.DnsResponseCode BADKEY;
    public static final io.netty.handler.codec.dns.DnsResponseCode BADTIME;
    public static final io.netty.handler.codec.dns.DnsResponseCode BADMODE;
    public static final io.netty.handler.codec.dns.DnsResponseCode BADNAME;
    public static final io.netty.handler.codec.dns.DnsResponseCode BADALG;
    private final int code;
    private final java.lang.String name;
    private java.lang.String text;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.dns.DnsResponseCode valueOf(int arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponseCode.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsResponseCode.NOERROR, io.netty.handler.codec.dns.DnsResponseCode.FORMERR, io.netty.handler.codec.dns.DnsResponseCode.SERVFAIL, io.netty.handler.codec.dns.DnsResponseCode.NXDOMAIN, io.netty.handler.codec.dns.DnsResponseCode.NOTIMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DnsResponseCode(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "UNKNOWN"
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponseCode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsResponseCode(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "code: ", " (expected: 0 ~ 65535)", "name"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsResponseCode.code, io.netty.handler.codec.dns.DnsResponseCode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int intValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DnsResponseCode.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(io.netty.handler.codec.dns.DnsResponseCode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponseCode.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponseCode.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponseCode.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.dns.DnsResponseCode.intValue, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.dns.DnsResponseCode.text, io.netty.handler.codec.dns.DnsResponseCode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DnsResponseCode.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
