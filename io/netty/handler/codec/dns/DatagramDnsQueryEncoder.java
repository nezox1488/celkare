package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DatagramDnsQueryEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DatagramDnsQueryEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.dns.DnsRecordEncoder recordEncoder;

    // ========== МЕТОДЫ ==========

    public DatagramDnsQueryEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQueryEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordEncoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DatagramDnsQueryEncoder(io.netty.handler.codec.dns.DnsRecordEncoder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "recordEncoder"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQueryEncoder.recordEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.AddressedEnvelope arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.channel.AddressedEnvelope.recipient, io.netty.channel.AddressedEnvelope.content, io.netty.handler.codec.dns.DatagramDnsQueryEncoder.allocateBuffer, io.netty.handler.codec.dns.DatagramDnsQueryEncoder.encodeHeader, io.netty.handler.codec.dns.DatagramDnsQueryEncoder.encodeQuestions и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.ADDITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.AddressedEnvelope arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.ioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void encodeHeader(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.handler.codec.dns.DnsQuery.id, io.netty.buffer.ByteBuf.writeShort, io.netty.handler.codec.dns.DnsQuery.opCode, io.netty.handler.codec.dns.DnsOpCode.byteValue, io.netty.handler.codec.dns.DnsQuery.isRecursionDesired
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.handler.codec.dns.DnsSection.ADDITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeQuestions(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.dns.DnsQuery.count, io.netty.handler.codec.dns.DnsQuery.recordAt, io.netty.handler.codec.dns.DnsRecordEncoder.encodeQuestion
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.handler.codec.dns.DatagramDnsQueryEncoder.recordEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeRecords(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.handler.codec.dns.DnsSection arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.dns.DnsQuery.count, io.netty.handler.codec.dns.DnsQuery.recordAt, io.netty.handler.codec.dns.DnsRecordEncoder.encodeRecord
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQueryEncoder.recordEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQueryEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
