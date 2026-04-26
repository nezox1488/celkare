package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2109DomainHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2109DomainHandler implements org.apache.http.cookie.CookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public RFC2109DomainHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 26
        // Строковые константы: "Cookie", "Missing value for domain attri...", "Blank value for domain attribu..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.MalformedCookieException.<init>, java.lang.String.trim, java.lang.String.length, org.apache.http.cookie.SetCookie.setDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 157
        // Строковые константы: "Cookie", "Cookie origin", "Cookie domain may not be null" и еще 13
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getHost, org.apache.http.cookie.Cookie.getDomain, org.apache.http.cookie.CookieRestrictionViolationException.<init>, java.lang.String.equals и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Cookie", "Cookie origin", "."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getHost, org.apache.http.cookie.Cookie.getDomain, java.lang.String.equals, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
