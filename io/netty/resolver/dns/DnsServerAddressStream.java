package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsServerAddressStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsServerAddressStream {

    // ========== МЕТОДЫ ==========

    public abstract java.net.InetSocketAddress next();

    public abstract int size();

    public abstract io.netty.resolver.dns.DnsServerAddressStream duplicate();

}
