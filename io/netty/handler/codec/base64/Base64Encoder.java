package io.netty.handler.codec.base64;

// Декомпилировано с демаппингом из: io/netty/handler/codec/base64/Base64Encoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Base64Encoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final boolean breakLines;
    private final io.netty.handler.codec.base64.Base64Dialect dialect;

    // ========== МЕТОДЫ ==========

    public Base64Encoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.base64.Base64Encoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64Encoder(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.base64.Base64Encoder.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Base64Encoder(boolean arg0, io.netty.handler.codec.base64.Base64Dialect arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "dialect"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Encoder.breakLines, io.netty.handler.codec.base64.Base64Encoder.dialect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.base64.Base64.encode, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.base64.Base64Encoder.breakLines, io.netty.handler.codec.base64.Base64Encoder.dialect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.base64.Base64Encoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
