package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/SmtpResponseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SmtpResponseDecoder extends io.netty.handler.codec.LineBasedFrameDecoder {

    // ========== ПОЛЯ ==========
    private java.util.List details;

    // ========== МЕТОДЫ ==========

    public SmtpResponseDecoder(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.LineBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.smtp.SmtpResponse decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 125
        // Вызовы методов: io.netty.handler.codec.LineBasedFrameDecoder.decode, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.smtp.SmtpResponseDecoder.newDecoderException, io.netty.handler.codec.smtp.SmtpResponseDecoder.parseCode и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.smtp.SmtpResponseDecoder.details
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.DecoderException newDecoderException(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "Received invalid line: '"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.buffer.ByteBuf.toString, java.lang.StringBuilder.toString, io.netty.handler.codec.DecoderException.<init>
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int parseCode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.smtp.SmtpResponseDecoder.parseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int parseNumber(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Character.digit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpResponseDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
