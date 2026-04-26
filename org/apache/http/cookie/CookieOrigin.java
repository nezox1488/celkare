package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/CookieOrigin.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class CookieOrigin {

    // ========== ПОЛЯ ==========
    private final java.lang.String host;
    private final int port;
    private final java.lang.String path;
    private final boolean secure;

    // ========== МЕТОДЫ ==========

    public CookieOrigin(java.lang.String arg0, int arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 39
        // Строковые константы: "Host", "Port", "Path" и еще 1
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notBlank, org.apache.http.util.Args.notNegative, org.apache.http.util.Args.notNull, java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.http.cookie.CookieOrigin.host, org.apache.http.cookie.CookieOrigin.port, org.apache.http.cookie.CookieOrigin.path, org.apache.http.cookie.CookieOrigin.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.cookie.CookieOrigin.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.cookie.CookieOrigin.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.cookie.CookieOrigin.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSecure() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.cookie.CookieOrigin.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 43
        // Строковые константы: "(secure)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.cookie.CookieOrigin.secure, org.apache.http.cookie.CookieOrigin.host, org.apache.http.cookie.CookieOrigin.port, org.apache.http.cookie.CookieOrigin.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
