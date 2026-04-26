package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Headers$PseudoHeaderName.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum Http2Headers$PseudoHeaderName extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName METHOD;
    public static final io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName SCHEME;
    public static final io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName AUTHORITY;
    public static final io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName PATH;
    public static final io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName STATUS;
    private static final char PSEUDO_HEADER_PREFIX = 58;
    private static final byte PSEUDO_HEADER_PREFIX_BYTE = 58;
    private final io.netty.util.AsciiString value;
    private final boolean requestOnly;
    private static final io.netty.handler.codec.http2.CharSequenceMap PSEUDO_HEADERS;
    private static final io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.http2.Http2Headers$PseudoHeaderName;.clone
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Http2Headers$PseudoHeaderName(java.lang.String arg0, int arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Enum.<init>, io.netty.util.AsciiString.cached
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.requestOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.AsciiString value() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasPseudoHeaderFormat(java.lang.CharSequence arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.byteAt, java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPseudoHeader(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.CharSequenceMap.contains
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.PSEUDO_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName getPseudoHeader(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.CharSequenceMap.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.PSEUDO_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRequestOnly() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.requestOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
