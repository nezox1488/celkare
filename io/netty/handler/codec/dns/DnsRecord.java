package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsRecord {

    // ========== ПОЛЯ ==========
    public static final int CLASS_IN = 1;
    public static final int CLASS_CSNET = 2;
    public static final int CLASS_CHAOS = 3;
    public static final int CLASS_HESIOD = 4;
    public static final int CLASS_NONE = 254;
    public static final int CLASS_ANY = 255;

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String name();

    public abstract io.netty.handler.codec.dns.DnsRecordType type();

    public abstract int dnsClass();

    public abstract long timeToLive();

}
