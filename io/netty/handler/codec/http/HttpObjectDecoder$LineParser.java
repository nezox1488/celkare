package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectDecoder$LineParser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpObjectDecoder$LineParser extends io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser {

    // ========== МЕТОДЫ ==========

    HttpObjectDecoder$LineParser(io.netty.util.internal.AppendableCharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.internal.AppendableCharSequence parse(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder$LineParser.reset, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.TooLongFrameException newException(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "An HTTP line is larger than ", " bytes."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
