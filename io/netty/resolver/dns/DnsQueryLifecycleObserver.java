package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsQueryLifecycleObserver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsQueryLifecycleObserver {

    // ========== МЕТОДЫ ==========

    public abstract void queryWritten(java.net.InetSocketAddress arg0, io.netty.channel.ChannelFuture arg1);

    public abstract void queryCancelled(int arg0);

    public abstract io.netty.resolver.dns.DnsQueryLifecycleObserver queryRedirected(java.util.List arg0);

    public abstract io.netty.resolver.dns.DnsQueryLifecycleObserver queryCNAMEd(io.netty.handler.codec.dns.DnsQuestion arg0);

    public abstract io.netty.resolver.dns.DnsQueryLifecycleObserver queryNoAnswer(io.netty.handler.codec.dns.DnsResponseCode arg0);

    public abstract void queryFailed(java.lang.Throwable arg0);

    public abstract void querySucceed();

}
