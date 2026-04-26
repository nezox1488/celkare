package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsOptPseudoRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsOptPseudoRecord implements io.netty.handler.codec.dns.DnsRecord {

    // ========== МЕТОДЫ ==========

    public abstract int extendedRcode();

    public abstract int version();

    public abstract int flags();

}
