package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySessionStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdySessionStatus implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.spdy.SpdySessionStatus OK;
    public static final io.netty.handler.codec.spdy.SpdySessionStatus PROTOCOL_ERROR;
    public static final io.netty.handler.codec.spdy.SpdySessionStatus INTERNAL_ERROR;
    private final int code;
    private final java.lang.String statusPhrase;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.spdy.SpdySessionStatus valueOf(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "UNKNOWN ("
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.spdy.SpdySessionStatus.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionStatus.OK, io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR, io.netty.handler.codec.spdy.SpdySessionStatus.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SpdySessionStatus(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "statusPhrase"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionStatus.code, io.netty.handler.codec.spdy.SpdySessionStatus.statusPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int code() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String statusPhrase() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionStatus.statusPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionStatus.statusPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(io.netty.handler.codec.spdy.SpdySessionStatus arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionStatus.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
