package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/CookieDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CookieDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.handler.codec.http.CookieDecoder STRICT;
    private static final io.netty.handler.codec.http.CookieDecoder LAX;
    private static final java.lang.String COMMENT = "Comment";
    private static final java.lang.String COMMENTURL = "CommentURL";
    private static final java.lang.String DISCARD = "Discard";
    private static final java.lang.String PORT = "Port";
    private static final java.lang.String VERSION = "Version";
    private final boolean strict;

    // ========== МЕТОДЫ ==========

    public static java.util.Set decode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.CookieDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set decode(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.CookieDecoder.doDecode
        // Доступ к полям: io.netty.handler.codec.http.CookieDecoder.STRICT, io.netty.handler.codec.http.CookieDecoder.LAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Set doDecode(java.lang.String arg0) {
        // Байткод инструкций: 324
        // Строковые константы: "Version", "", "Discard" и еще 11
        // Числовые константы: -9223372036854775808, 1000, 1000
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.handler.codec.http.CookieDecoder.extractKeyValuePairs, java.util.List.isEmpty, java.util.Collections.emptySet, java.util.List.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void extractKeyValuePairs(java.lang.String arg0, java.util.List arg1, java.util.List arg2) {
        // Байткод инструкций: 207
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private CookieDecoder(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, io.netty.util.internal.logging.InternalLoggerFactory.getInstance
        // Доступ к полям: io.netty.handler.codec.http.CookieDecoder.logger, io.netty.handler.codec.http.CookieDecoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http.DefaultCookie initCookie(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 108
        // Строковые константы: "Skipping cookie with null name", "Skipping cookie with null valu...", "Skipping cookie because starti..." и еще 2
        // Вызовы методов: java.lang.String.length, io.netty.util.internal.logging.InternalLogger.debug, io.netty.handler.codec.http.CookieUtil.unwrapValue, io.netty.handler.codec.http.CookieUtil.firstInvalidCookieNameOctet, io.netty.util.internal.logging.InternalLogger.isDebugEnabled и другие...
        // Доступ к полям: io.netty.handler.codec.http.CookieDecoder.logger, io.netty.handler.codec.http.CookieDecoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
