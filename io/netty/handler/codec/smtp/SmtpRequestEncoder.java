package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/SmtpRequestEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SmtpRequestEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private static final int CRLF_SHORT = 3338;
    private static final byte SP = 32;
    private static final io.netty.buffer.ByteBuf DOT_CRLF_BUFFER;
    private boolean contentExpected;

    // ========== МЕТОДЫ ==========

    public SmtpRequestEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 110
        // Строковые константы: "SmtpContent expected", "No SmtpContent expected"
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpRequest.command, io.netty.handler.codec.smtp.SmtpCommand.equals, java.lang.IllegalStateException.<init>, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer и другие...
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpRequestEncoder.contentExpected, io.netty.handler.codec.smtp.SmtpCommand.RSET, io.netty.handler.codec.smtp.SmtpRequestEncoder.DOT_CRLF_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeParameters(java.util.List arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.List.isEmpty, io.netty.buffer.ByteBuf.writeByte, java.util.List.size, java.util.List.get, io.netty.buffer.ByteBufUtil.writeAscii и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
