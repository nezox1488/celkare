package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockRawDecoder$State.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final enum SpdyHeaderBlockRawDecoder$State extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State READ_NUM_HEADERS;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State READ_NAME_LENGTH;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State READ_NAME;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State SKIP_NAME;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State READ_VALUE_LENGTH;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State READ_VALUE;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State SKIP_VALUE;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State END_HEADER_BLOCK;
    public static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State ERROR;
    private static final io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State;.clone
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SpdyHeaderBlockRawDecoder$State(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
