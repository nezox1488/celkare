package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/CookieDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class CookieDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.logging.InternalLogger logger;
    private final boolean strict;

    // ========== МЕТОДЫ ==========

    protected CookieDecoder(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, io.netty.util.internal.logging.InternalLoggerFactory.getInstance
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieDecoder.logger, io.netty.handler.codec.http.cookie.CookieDecoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.cookie.DefaultCookie initCookie(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 121
        // Строковые константы: "Skipping cookie with null name", "Skipping cookie with null valu...", "Skipping cookie because starti..." и еще 2
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.debug, java.nio.CharBuffer.wrap, io.netty.handler.codec.http.cookie.CookieUtil.unwrapValue, java.lang.String.substring, io.netty.handler.codec.http.cookie.CookieUtil.firstInvalidCookieNameOctet и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieDecoder.logger, io.netty.handler.codec.http.cookie.CookieDecoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
