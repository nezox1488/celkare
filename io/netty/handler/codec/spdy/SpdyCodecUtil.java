package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyCodecUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SpdyCodecUtil {

    // ========== ПОЛЯ ==========
    static final int SPDY_SESSION_STREAM_ID = 0;
    static final int SPDY_HEADER_TYPE_OFFSET = 2;
    static final int SPDY_HEADER_FLAGS_OFFSET = 4;
    static final int SPDY_HEADER_LENGTH_OFFSET = 5;
    static final int SPDY_HEADER_SIZE = 8;
    static final int SPDY_MAX_LENGTH = 16777215;
    static final byte SPDY_DATA_FLAG_FIN = 1;
    static final int SPDY_DATA_FRAME = 0;
    static final int SPDY_SYN_STREAM_FRAME = 1;
    static final int SPDY_SYN_REPLY_FRAME = 2;
    static final int SPDY_RST_STREAM_FRAME = 3;
    static final int SPDY_SETTINGS_FRAME = 4;
    static final int SPDY_PUSH_PROMISE_FRAME = 5;
    static final int SPDY_PING_FRAME = 6;
    static final int SPDY_GOAWAY_FRAME = 7;
    static final int SPDY_HEADERS_FRAME = 8;
    static final int SPDY_WINDOW_UPDATE_FRAME = 9;
    static final byte SPDY_FLAG_FIN = 1;
    static final byte SPDY_FLAG_UNIDIRECTIONAL = 2;
    static final byte SPDY_SETTINGS_CLEAR = 1;
    static final byte SPDY_SETTINGS_PERSIST_VALUE = 1;
    static final byte SPDY_SETTINGS_PERSISTED = 2;
    static final int SPDY_SETTINGS_MAX_ID = 16777215;
    static final int SPDY_MAX_NV_LENGTH = 65535;
    static final byte[] SPDY_DICT;

    // ========== МЕТОДЫ ==========

    private SpdyCodecUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int getUnsignedShort(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getUnsignedMedium(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getUnsignedInt(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getSignedInt(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean isServerId(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void validateHeaderName(java.lang.CharSequence arg0) {
        // Байткод инструкций: 92
        // Строковые константы: "name", "name cannot be length zero", "name exceeds allowable length:..." и еще 3
        // Числовые константы: 65535
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void validateHeaderValue(java.lang.CharSequence arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "value", "value contains null character:..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
