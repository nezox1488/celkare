package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class HttpObjectDecoder$HeaderParser implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.AppendableCharSequence seq;
    private final int maxLength;
    private int size;

    // ========== МЕТОДЫ ==========

    HttpObjectDecoder$HeaderParser(io.netty.util.internal.AppendableCharSequence arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.seq, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.internal.AppendableCharSequence parse(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.reset, io.netty.buffer.ByteBuf.forEachByte, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.size, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean process(byte arg0) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.newException, io.netty.util.internal.AppendableCharSequence.append
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.size, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.maxLength, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.TooLongFrameException newException(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "HTTP header is larger than ", " bytes."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
