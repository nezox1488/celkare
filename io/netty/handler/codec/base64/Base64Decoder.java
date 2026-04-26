package io.netty.handler.codec.base64;

// Декомпилировано с демаппингом из: io/netty/handler/codec/base64/Base64Decoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Base64Decoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.base64.Base64Dialect dialect;

    // ========== МЕТОДЫ ==========

    public Base64Decoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.base64.Base64Decoder.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64Decoder(io.netty.handler.codec.base64.Base64Dialect arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "dialect"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Decoder.dialect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.base64.Base64.decode, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.base64.Base64Decoder.dialect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.base64.Base64Decoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
