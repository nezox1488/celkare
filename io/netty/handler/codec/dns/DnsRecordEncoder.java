package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsRecordEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsRecordEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.dns.DnsRecordEncoder DEFAULT;

    // ========== МЕТОДЫ ==========

    public abstract void encodeQuestion(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception;

    public abstract void encodeRecord(io.netty.handler.codec.dns.DnsRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception;

}
