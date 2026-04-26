package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsRecordDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DnsRecordDecoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.dns.DnsRecordDecoder DEFAULT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.dns.DnsQuestion decodeQuestion(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    public abstract io.netty.handler.codec.dns.DnsRecord decodeRecord(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

}
