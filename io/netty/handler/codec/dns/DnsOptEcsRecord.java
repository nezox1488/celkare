package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsOptEcsRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsOptEcsRecord implements io.netty.handler.codec.dns.DnsOptPseudoRecord {

    // ========== МЕТОДЫ ==========

    public abstract int sourcePrefixLength();

    public abstract int scopePrefixLength();

    public abstract byte[] address();

}
