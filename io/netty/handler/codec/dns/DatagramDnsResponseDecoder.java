package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DatagramDnsResponseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DatagramDnsResponseDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.dns.DnsRecordDecoder recordDecoder;

    // ========== МЕТОДЫ ==========

    public DatagramDnsResponseDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsResponseDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordDecoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DatagramDnsResponseDecoder(io.netty.handler.codec.dns.DnsRecordDecoder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "recordDecoder"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsResponseDecoder.recordDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.socket.DatagramPacket arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.handler.codec.dns.DatagramDnsResponseDecoder.newResponse, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.dns.DatagramDnsResponseDecoder.decodeQuestions, io.netty.handler.codec.dns.DatagramDnsResponseDecoder.decodeRecords и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.ANSWER, io.netty.handler.codec.dns.DnsSection.AUTHORITY, io.netty.handler.codec.dns.DnsSection.ADDITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.codec.dns.DnsResponse newResponse(io.netty.channel.socket.DatagramPacket arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 109
        // Строковые константы: "not a response"
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.CorruptedFrameException.<init>, io.netty.channel.socket.DatagramPacket.sender, io.netty.channel.socket.DatagramPacket.recipient, io.netty.handler.codec.dns.DnsOpCode.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void decodeQuestions(io.netty.handler.codec.dns.DnsResponse arg0, io.netty.buffer.ByteBuf arg1, int arg2) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordDecoder.decodeQuestion, io.netty.handler.codec.dns.DnsResponse.addRecord
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.handler.codec.dns.DatagramDnsResponseDecoder.recordDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeRecords(io.netty.handler.codec.dns.DnsResponse arg0, io.netty.handler.codec.dns.DnsSection arg1, io.netty.buffer.ByteBuf arg2, int arg3) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecordDecoder.decodeRecord, io.netty.handler.codec.dns.DnsResponse.addRecord
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsResponseDecoder.recordDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsResponseDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
