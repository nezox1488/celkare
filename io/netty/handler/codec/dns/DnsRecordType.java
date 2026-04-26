package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsRecordType.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DnsRecordType implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.dns.DnsRecordType field60;
    public static final io.netty.handler.codec.dns.DnsRecordType NS;
    public static final io.netty.handler.codec.dns.DnsRecordType CNAME;
    public static final io.netty.handler.codec.dns.DnsRecordType SOA;
    public static final io.netty.handler.codec.dns.DnsRecordType PTR;
    public static final io.netty.handler.codec.dns.DnsRecordType MX;
    public static final io.netty.handler.codec.dns.DnsRecordType TXT;
    public static final io.netty.handler.codec.dns.DnsRecordType RP;
    public static final io.netty.handler.codec.dns.DnsRecordType AFSDB;
    public static final io.netty.handler.codec.dns.DnsRecordType SIG;
    public static final io.netty.handler.codec.dns.DnsRecordType KEY;
    public static final io.netty.handler.codec.dns.DnsRecordType AAAA;
    public static final io.netty.handler.codec.dns.DnsRecordType LOC;
    public static final io.netty.handler.codec.dns.DnsRecordType SRV;
    public static final io.netty.handler.codec.dns.DnsRecordType NAPTR;
    public static final io.netty.handler.codec.dns.DnsRecordType KX;
    public static final io.netty.handler.codec.dns.DnsRecordType CERT;
    public static final io.netty.handler.codec.dns.DnsRecordType DNAME;
    public static final io.netty.handler.codec.dns.DnsRecordType OPT;
    public static final io.netty.handler.codec.dns.DnsRecordType APL;
    public static final io.netty.handler.codec.dns.DnsRecordType DS;
    public static final io.netty.handler.codec.dns.DnsRecordType SSHFP;
    public static final io.netty.handler.codec.dns.DnsRecordType IPSECKEY;
    public static final io.netty.handler.codec.dns.DnsRecordType RRSIG;
    public static final io.netty.handler.codec.dns.DnsRecordType NSEC;
    public static final io.netty.handler.codec.dns.DnsRecordType DNSKEY;
    public static final io.netty.handler.codec.dns.DnsRecordType DHCID;
    public static final io.netty.handler.codec.dns.DnsRecordType NSEC3;
    public static final io.netty.handler.codec.dns.DnsRecordType NSEC3PARAM;
    public static final io.netty.handler.codec.dns.DnsRecordType TLSA;
    public static final io.netty.handler.codec.dns.DnsRecordType HIP;
    public static final io.netty.handler.codec.dns.DnsRecordType SPF;
    public static final io.netty.handler.codec.dns.DnsRecordType TKEY;
    public static final io.netty.handler.codec.dns.DnsRecordType TSIG;
    public static final io.netty.handler.codec.dns.DnsRecordType IXFR;
    public static final io.netty.handler.codec.dns.DnsRecordType AXFR;
    public static final io.netty.handler.codec.dns.DnsRecordType ANY;
    public static final io.netty.handler.codec.dns.DnsRecordType CAA;
    public static final io.netty.handler.codec.dns.DnsRecordType TA;
    public static final io.netty.handler.codec.dns.DnsRecordType DLV;
    private static final java.util.Map BY_NAME;
    private static final io.netty.util.collection.IntObjectHashMap BY_TYPE;
    private static final java.lang.String EXPECTED;
    private final int intValue;
    private final java.lang.String name;
    private java.lang.String text;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.dns.DnsRecordType valueOf(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.get, io.netty.handler.codec.dns.DnsRecordType.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.BY_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.dns.DnsRecordType valueOf(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "name: "
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.BY_NAME, io.netty.handler.codec.dns.DnsRecordType.EXPECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DnsRecordType(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "UNKNOWN"
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsRecordType(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "intValue: ", " (expected: 0 ~ 65535)"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.intValue, io.netty.handler.codec.dns.DnsRecordType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int intValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.dns.DnsRecordType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordType.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.dns.DnsRecordType.intValue, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.text, io.netty.handler.codec.dns.DnsRecordType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordType.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
