package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsQueryLifecycleObserverFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsQueryLifecycleObserverFactory {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.resolver.dns.DnsQueryLifecycleObserver newDnsQueryLifecycleObserver(io.netty.handler.codec.dns.DnsQuestion arg0);

}
