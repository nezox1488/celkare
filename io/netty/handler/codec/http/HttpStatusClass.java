package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpStatusClass.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public enum HttpStatusClass extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.HttpStatusClass INFORMATIONAL;
    public static final io.netty.handler.codec.http.HttpStatusClass SUCCESS;
    public static final io.netty.handler.codec.http.HttpStatusClass REDIRECTION;
    public static final io.netty.handler.codec.http.HttpStatusClass CLIENT_ERROR;
    public static final io.netty.handler.codec.http.HttpStatusClass SERVER_ERROR;
    public static final io.netty.handler.codec.http.HttpStatusClass UNKNOWN;
    private final int min;
    private final int max;
    private final io.netty.util.AsciiString defaultReasonPhrase;
    private static final io.netty.handler.codec.http.HttpStatusClass[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http.HttpStatusClass[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.http.HttpStatusClass;.clone
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpStatusClass valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpStatusClass valueOf(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.http.HttpStatusClass.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL, io.netty.handler.codec.http.HttpStatusClass.SUCCESS, io.netty.handler.codec.http.HttpStatusClass.REDIRECTION, io.netty.handler.codec.http.HttpStatusClass.CLIENT_ERROR, io.netty.handler.codec.http.HttpStatusClass.SERVER_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpStatusClass valueOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.handler.codec.http.HttpStatusClass.isDigit, io.netty.handler.codec.http.HttpStatusClass.digit, io.netty.handler.codec.http.HttpStatusClass.valueOf
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int digit(char arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isDigit(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private HttpStatusClass(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Enum.<init>, io.netty.util.AsciiString.cached
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.min, io.netty.handler.codec.http.HttpStatusClass.max, io.netty.handler.codec.http.HttpStatusClass.defaultReasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.min, io.netty.handler.codec.http.HttpStatusClass.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.util.AsciiString defaultReasonPhrase() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.defaultReasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HttpStatusClass(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4, io.netty.handler.codec.http.HttpStatusClass$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpStatusClass.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
