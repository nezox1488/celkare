package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DefaultDnsRecordEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultDnsRecordEncoder implements io.netty.handler.codec.dns.DnsRecordEncoder {

    // ========== ПОЛЯ ==========
    private static final int PREFIX_MASK = 7;

    // ========== МЕТОДЫ ==========

    protected DefaultDnsRecordEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void encodeQuestion(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.dns.DnsQuestion.name, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeName, io.netty.handler.codec.dns.DnsQuestion.type, io.netty.handler.codec.dns.DnsRecordType.intValue, io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encodeRecord(io.netty.handler.codec.dns.DnsRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeQuestion, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodePtrRecord, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeOptEcsRecord, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeOptPseudoRecord, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeRawRecord и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeRecord0(io.netty.handler.codec.dns.DnsRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecord.name, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeName, io.netty.handler.codec.dns.DnsRecord.type, io.netty.handler.codec.dns.DnsRecordType.intValue, io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodePtrRecord(io.netty.handler.codec.dns.DnsPtrRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeRecord0, io.netty.handler.codec.dns.DnsPtrRecord.hostname, io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeOptPseudoRecord(io.netty.handler.codec.dns.DnsOptPseudoRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeRecord0, io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeOptEcsRecord(io.netty.handler.codec.dns.DnsOptEcsRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 126
        // Строковые константы: ": ", " (expected: 0 >= "
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeRecord0, io.netty.handler.codec.dns.DnsOptEcsRecord.sourcePrefixLength, io.netty.handler.codec.dns.DnsOptEcsRecord.scopePrefixLength, io.netty.handler.codec.dns.DnsOptEcsRecord.address, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.IPv4, io.netty.channel.socket.InternetProtocolFamily.IPv6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int calculateEcsAddressLength(int arg0, int arg1) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void encodeRawRecord(io.netty.handler.codec.dns.DnsRawRecord arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRecordEncoder.encodeRecord0, io.netty.handler.codec.dns.DnsRawRecord.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.writeShort, io.netty.buffer.ByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encodeName(java.lang.String arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 52
        // Строковые константы: ".", "\."
        // Вызовы методов: java.lang.String.equals, io.netty.buffer.ByteBuf.writeByte, java.lang.String.split, java.lang.String.length, io.netty.buffer.ByteBufUtil.writeAscii и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte padWithZeros(byte arg0, int arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "lowOrderBitsToPreserve: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
