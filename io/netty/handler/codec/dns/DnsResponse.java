package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsResponse implements io.netty.handler.codec.dns.DnsMessage {

    // ========== МЕТОДЫ ==========

    public abstract boolean isAuthoritativeAnswer();

    public abstract io.netty.handler.codec.dns.DnsResponse setAuthoritativeAnswer(boolean arg0);

    public abstract boolean isTruncated();

    public abstract io.netty.handler.codec.dns.DnsResponse setTruncated(boolean arg0);

    public abstract boolean isRecursionAvailable();

    public abstract io.netty.handler.codec.dns.DnsResponse setRecursionAvailable(boolean arg0);

    public abstract io.netty.handler.codec.dns.DnsResponseCode code();

    public abstract io.netty.handler.codec.dns.DnsResponse setCode(io.netty.handler.codec.dns.DnsResponseCode arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse setId(int arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse setRecursionDesired(boolean arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse setZ(int arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1);

    public abstract io.netty.handler.codec.dns.DnsResponse addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1);

    public abstract io.netty.handler.codec.dns.DnsResponse addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2);

    public abstract io.netty.handler.codec.dns.DnsResponse clear(io.netty.handler.codec.dns.DnsSection arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse clear();

    public abstract io.netty.handler.codec.dns.DnsResponse touch();

    public abstract io.netty.handler.codec.dns.DnsResponse touch(java.lang.Object arg0);

    public abstract io.netty.handler.codec.dns.DnsResponse retain();

    public abstract io.netty.handler.codec.dns.DnsResponse retain(int arg0);

}
