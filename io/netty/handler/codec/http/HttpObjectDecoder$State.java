package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectDecoder$State.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final enum HttpObjectDecoder$State extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State SKIP_CONTROL_CHARS;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_INITIAL;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_HEADER;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_VARIABLE_LENGTH_CONTENT;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_FIXED_LENGTH_CONTENT;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_CHUNK_SIZE;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_CHUNKED_CONTENT;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_CHUNK_DELIMITER;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State READ_CHUNK_FOOTER;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State BAD_MESSAGE;
    public static final io.netty.handler.codec.http.HttpObjectDecoder$State UPGRADED;
    private static final io.netty.handler.codec.http.HttpObjectDecoder$State[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http.HttpObjectDecoder$State[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.http.HttpObjectDecoder$State;.clone
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$State.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpObjectDecoder$State valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HttpObjectDecoder$State(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
