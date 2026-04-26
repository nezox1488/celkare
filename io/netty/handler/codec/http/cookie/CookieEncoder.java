package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/CookieEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class CookieEncoder {

    // ========== ПОЛЯ ==========
    protected final boolean strict;

    // ========== МЕТОДЫ ==========

    protected CookieEncoder(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieEncoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void validateCookie(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "Cookie name contains an invali...", "Cookie value wrapping quotes a...", "Cookie value contains an inval..."
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.firstInvalidCookieNameOctet, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.charAt, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.CookieEncoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
