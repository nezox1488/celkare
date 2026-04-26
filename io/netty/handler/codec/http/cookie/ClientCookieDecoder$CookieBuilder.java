package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/ClientCookieDecoder$CookieBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ClientCookieDecoder$CookieBuilder {

    // ========== ПОЛЯ ==========
    private final java.lang.String header;
    private final io.netty.handler.codec.http.cookie.DefaultCookie cookie;
    private java.lang.String domain;
    private java.lang.String path;
    private long maxAge;
    private int expiresStart;
    private int expiresEnd;
    private boolean secure;
    private boolean httpOnly;

    // ========== МЕТОДЫ ==========

    ClientCookieDecoder$CookieBuilder(io.netty.handler.codec.http.cookie.DefaultCookie arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.maxAge, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.cookie, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long mergeMaxAgeAndExpires() {
        // Байткод инструкций: 50
        // Числовые константы: -9223372036854775808, 1000, 1000, -9223372036854775808
        // Вызовы методов: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.isValueDefined, io.netty.handler.codec.DateFormatter.parseHttpDate, java.util.Date.getTime, java.lang.System.currentTimeMillis
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.maxAge, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.expiresStart, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.expiresEnd, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    io.netty.handler.codec.http.cookie.Cookie cookie() {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.setDomain, io.netty.handler.codec.http.cookie.DefaultCookie.setPath, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.mergeMaxAgeAndExpires, io.netty.handler.codec.http.cookie.DefaultCookie.setMaxAge, io.netty.handler.codec.http.cookie.DefaultCookie.setSecure
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.cookie, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.domain, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.path, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.secure, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.httpOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void appendAttribute(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.parse4, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.parse6, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.parse7, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.parse8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parse4(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "Path"
        // Вызовы методов: java.lang.String.regionMatches, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.computeValue
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parse6(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "Domain", "Secure"
        // Вызовы методов: java.lang.String.regionMatches, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.computeValue
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.domain, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setMaxAge(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Long.parseLong, java.lang.Math.max
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.maxAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parse7(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Expires", "Max-Age"
        // Вызовы методов: java.lang.String.regionMatches, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.computeValue, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.setMaxAge
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.expiresStart, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.expiresEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parse8(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "HTTPOnly"
        // Вызовы методов: java.lang.String.regionMatches
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header, io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.httpOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isValueDefined(int arg0, int arg1) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String computeValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.isValueDefined, java.lang.String.substring
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieDecoder$CookieBuilder.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
