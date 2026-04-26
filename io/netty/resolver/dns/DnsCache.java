package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsCache.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsCache {

    // ========== МЕТОДЫ ==========

    public abstract void clear();

    public abstract boolean clear(java.lang.String arg0);

    public abstract java.util.List get(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1);

    public abstract io.netty.resolver.dns.DnsCacheEntry cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.net.InetAddress arg2, long arg3, io.netty.channel.EventLoop arg4);

    public abstract io.netty.resolver.dns.DnsCacheEntry cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.lang.Throwable arg2, io.netty.channel.EventLoop arg3);

}
