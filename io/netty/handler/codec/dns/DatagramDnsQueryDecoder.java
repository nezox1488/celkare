package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DatagramDnsQueryDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DatagramDnsQueryDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.dns.DnsRecordDecoder recordDecoder;

    // ========== МЕТОДЫ ==========

    public DatagramDnsQueryDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQueryDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordDecoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DatagramDnsQueryDecoder(io.netty.handler.codec.dns.DnsRecordDecoder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "recordDecoder"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQueryDecoder.recordDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.socket.DatagramPacket arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.handler.codec.dns.DatagramDnsQueryDecoder.newQuery, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.dns.DatagramDnsQueryDecoder.decodeQuestions, io.netty.handler.codec.dns.DatagramDnsQueryDecoder.decodeRecords и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.ANSWER, io.netty.handler.codec.dns.DnsSection.AUTHORITY, io.netty.handler.codec.dns.DnsSection.ADDITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.codec.dns.DnsQuery newQuery(io.netty.channel.socket.DatagramPacket arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "not a query"
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.CorruptedFrameException.<init>, io.netty.channel.socket.DatagramPacket.sender, io.netty.channel.socket.DatagramPacket.recipient, io.netty.handler.codec.dns.DnsOpCode.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void decodeQuestions(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.buffer.ByteBuf arg1, int arg2) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordDecoder.decodeQuestion, io.netty.handler.codec.dns.DnsQuery.addRecord
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.handler.codec.dns.DatagramDnsQueryDecoder.recordDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeRecords(io.netty.handler.codec.dns.DnsQuery arg0, io.netty.handler.codec.dns.DnsSection arg1, io.netty.buffer.ByteBuf arg2, int arg3) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordDecoder.decodeRecord, io.netty.handler.codec.dns.DnsQuery.addRecord
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQueryDecoder.recordDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQueryDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
