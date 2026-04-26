package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/AbstractDnsRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDnsRecord implements io.netty.handler.codec.dns.DnsRecord {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final io.netty.handler.codec.dns.DnsRecordType type;
    private final short dnsClass;
    private final long timeToLive;
    private int hashCode;

    // ========== МЕТОДЫ ==========

    protected AbstractDnsRecord(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsRecord.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractDnsRecord(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1, int arg2, long arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "timeToLive: ", " (expected: >= 0)", "name" и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.name, io.netty.handler.codec.dns.AbstractDnsRecord.type, io.netty.handler.codec.dns.AbstractDnsRecord.dnsClass, io.netty.handler.codec.dns.AbstractDnsRecord.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String appendTrailingDot(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRecordType type() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int dnsClass() {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.dnsClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long timeToLive() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.hashCode, io.netty.handler.codec.dns.AbstractDnsRecord.type, io.netty.handler.codec.dns.DnsRecordType.intValue, io.netty.handler.codec.dns.DnsRecord.type, io.netty.handler.codec.dns.AbstractDnsRecord.dnsClass и другие...
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.hashCode, io.netty.handler.codec.dns.AbstractDnsRecord.type, io.netty.handler.codec.dns.DnsRecordType.intValue, io.netty.handler.codec.dns.AbstractDnsRecord.dnsClass
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsRecord.hashCode, io.netty.handler.codec.dns.AbstractDnsRecord.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.dns.AbstractDnsRecord.name, io.netty.handler.codec.dns.AbstractDnsRecord.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
