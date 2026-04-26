package io.netty.handler.codec.string;

// Декомпилировано с демаппингом из: io/netty/handler/codec/string/StringEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StringEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;

    // ========== МЕТОДЫ ==========

    public StringEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, io.netty.handler.codec.string.StringEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringEncoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "charset"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.string.StringEncoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.CharSequence arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.CharSequence.length, io.netty.channel.ChannelHandlerContext.alloc, java.nio.CharBuffer.wrap, io.netty.buffer.ByteBufUtil.encodeString, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.string.StringEncoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.string.StringEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
