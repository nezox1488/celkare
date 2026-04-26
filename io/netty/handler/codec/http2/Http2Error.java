package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Error.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum Http2Error extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http2.Http2Error NO_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error PROTOCOL_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error INTERNAL_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error FLOW_CONTROL_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error SETTINGS_TIMEOUT;
    public static final io.netty.handler.codec.http2.Http2Error STREAM_CLOSED;
    public static final io.netty.handler.codec.http2.Http2Error FRAME_SIZE_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error REFUSED_STREAM;
    public static final io.netty.handler.codec.http2.Http2Error CANCEL;
    public static final io.netty.handler.codec.http2.Http2Error COMPRESSION_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error CONNECT_ERROR;
    public static final io.netty.handler.codec.http2.Http2Error ENHANCE_YOUR_CALM;
    public static final io.netty.handler.codec.http2.Http2Error INADEQUATE_SECURITY;
    public static final io.netty.handler.codec.http2.Http2Error HTTP_1_1_REQUIRED;
    private final long code;
    private static final io.netty.handler.codec.http2.Http2Error[] INT_TO_ENUM_MAP;
    private static final io.netty.handler.codec.http2.Http2Error[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http2.Http2Error[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.http2.Http2Error;.clone
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Error valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Http2Error(java.lang.String arg0, int arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long code() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static io.netty.handler.codec.http2.Http2Error valueOf(long arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.INT_TO_ENUM_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
