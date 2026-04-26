package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsMessage implements io.netty.util.ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract int method10();

    public abstract io.netty.handler.codec.dns.DnsMessage setId(int arg0);

    public abstract io.netty.handler.codec.dns.DnsOpCode opCode();

    public abstract io.netty.handler.codec.dns.DnsMessage setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0);

    public abstract boolean isRecursionDesired();

    public abstract io.netty.handler.codec.dns.DnsMessage setRecursionDesired(boolean arg0);

    public abstract int z();

    public abstract io.netty.handler.codec.dns.DnsMessage setZ(int arg0);

    public abstract int count(io.netty.handler.codec.dns.DnsSection arg0);

    public abstract int count();

    public abstract io.netty.handler.codec.dns.DnsRecord recordAt(io.netty.handler.codec.dns.DnsSection arg0);

    public abstract io.netty.handler.codec.dns.DnsRecord recordAt(io.netty.handler.codec.dns.DnsSection arg0, int arg1);

    public abstract io.netty.handler.codec.dns.DnsMessage setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1);

    public abstract io.netty.handler.codec.dns.DnsRecord setRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2);

    public abstract io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1);

    public abstract io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2);

    public abstract io.netty.handler.codec.dns.DnsRecord removeRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1);

    public abstract io.netty.handler.codec.dns.DnsMessage clear(io.netty.handler.codec.dns.DnsSection arg0);

    public abstract io.netty.handler.codec.dns.DnsMessage clear();

    public abstract io.netty.handler.codec.dns.DnsMessage touch();

    public abstract io.netty.handler.codec.dns.DnsMessage touch(java.lang.Object arg0);

    public abstract io.netty.handler.codec.dns.DnsMessage retain();

    public abstract io.netty.handler.codec.dns.DnsMessage retain(int arg0);

}
