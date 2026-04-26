package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsQuery.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsQuery implements io.netty.handler.codec.dns.DnsMessage {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.dns.DnsQuery setId(int arg0);

    public abstract io.netty.handler.codec.dns.DnsQuery setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0);

    public abstract io.netty.handler.codec.dns.DnsQuery setRecursionDesired(boolean arg0);

    public abstract io.netty.handler.codec.dns.DnsQuery setZ(int arg0);

    public abstract io.netty.handler.codec.dns.DnsQuery setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1);

    public abstract io.netty.handler.codec.dns.DnsQuery addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1);

    public abstract io.netty.handler.codec.dns.DnsQuery addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2);

    public abstract io.netty.handler.codec.dns.DnsQuery clear(io.netty.handler.codec.dns.DnsSection arg0);

    public abstract io.netty.handler.codec.dns.DnsQuery clear();

    public abstract io.netty.handler.codec.dns.DnsQuery touch();

    public abstract io.netty.handler.codec.dns.DnsQuery touch(java.lang.Object arg0);

    public abstract io.netty.handler.codec.dns.DnsQuery retain();

    public abstract io.netty.handler.codec.dns.DnsQuery retain(int arg0);

}
