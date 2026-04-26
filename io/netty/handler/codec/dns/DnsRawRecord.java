package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsRawRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsRawRecord implements io.netty.handler.codec.dns.DnsRecord, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.dns.DnsRawRecord copy();

    public abstract io.netty.handler.codec.dns.DnsRawRecord duplicate();

    public abstract io.netty.handler.codec.dns.DnsRawRecord retainedDuplicate();

    public abstract io.netty.handler.codec.dns.DnsRawRecord replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.dns.DnsRawRecord retain();

    public abstract io.netty.handler.codec.dns.DnsRawRecord retain(int arg0);

    public abstract io.netty.handler.codec.dns.DnsRawRecord touch();

    public abstract io.netty.handler.codec.dns.DnsRawRecord touch(java.lang.Object arg0);

}
