package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DefaultDnsRecordDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultDnsRecordDecoder implements io.netty.handler.codec.dns.DnsRecordDecoder {

    // ========== ПОЛЯ ==========
    static final java.lang.String ROOT = ".";

    // ========== МЕТОДЫ ==========

    protected DefaultDnsRecordDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.handler.codec.dns.DnsQuestion decodeQuestion(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordDecoder.decodeName, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.dns.DnsRecordType.valueOf, io.netty.handler.codec.dns.DefaultDnsQuestion.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.handler.codec.dns.DnsRecord decodeRecord(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.dns.DefaultDnsRecordDecoder.decodeName, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.dns.DnsRecordType.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.dns.DnsRecord decodeRecord(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1, int arg2, long arg3, io.netty.buffer.ByteBuf arg4, int arg5, int arg6) throws java.lang.Exception {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.buffer.ByteBuf.duplicate, io.netty.buffer.ByteBuf.setIndex, io.netty.handler.codec.dns.DefaultDnsRecordDecoder.decodeName0, io.netty.handler.codec.dns.DefaultDnsPtrRecord.<init>, io.netty.buffer.ByteBuf.retainedDuplicate
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.PTR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String decodeName0(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordDecoder.decodeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String decodeName(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 154
        // Строковые константы: ".", "truncated pointer in a name", "name has an out-of-range point..." и еще 3
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readableBytes, java.lang.StringBuilder.<init>, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readUnsignedByte и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
