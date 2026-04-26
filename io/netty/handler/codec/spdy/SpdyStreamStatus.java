package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyStreamStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyStreamStatus implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus PROTOCOL_ERROR;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus INVALID_STREAM;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus REFUSED_STREAM;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus UNSUPPORTED_VERSION;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus CANCEL;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus INTERNAL_ERROR;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus FLOW_CONTROL_ERROR;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus STREAM_IN_USE;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus STREAM_ALREADY_CLOSED;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus INVALID_CREDENTIALS;
    public static final io.netty.handler.codec.spdy.SpdyStreamStatus FRAME_TOO_LARGE;
    private final int code;
    private final java.lang.String statusPhrase;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.spdy.SpdyStreamStatus valueOf(int arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "0 is not a valid status code f...", "UNKNOWN ("
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.spdy.SpdyStreamStatus.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR, io.netty.handler.codec.spdy.SpdyStreamStatus.INVALID_STREAM, io.netty.handler.codec.spdy.SpdyStreamStatus.REFUSED_STREAM, io.netty.handler.codec.spdy.SpdyStreamStatus.UNSUPPORTED_VERSION, io.netty.handler.codec.spdy.SpdyStreamStatus.CANCEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SpdyStreamStatus(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "0 is not a valid status code f...", "statusPhrase"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyStreamStatus.code, io.netty.handler.codec.spdy.SpdyStreamStatus.statusPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int code() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyStreamStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String statusPhrase() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyStreamStatus.statusPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyStreamStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyStreamStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyStreamStatus.statusPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(io.netty.handler.codec.spdy.SpdyStreamStatus arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyStreamStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyStreamStatus.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
