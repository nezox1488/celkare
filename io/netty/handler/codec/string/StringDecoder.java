package io.netty.handler.codec.string;

// Декомпилировано с демаппингом из: io/netty/handler/codec/string/StringDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StringDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;

    // ========== МЕТОДЫ ==========

    public StringDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, io.netty.handler.codec.string.StringDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringDecoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "charset"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.string.StringDecoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.toString, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.string.StringDecoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.string.StringDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
