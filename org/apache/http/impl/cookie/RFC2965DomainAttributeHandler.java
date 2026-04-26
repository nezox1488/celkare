package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2965DomainAttributeHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2965DomainAttributeHandler implements org.apache.http.cookie.CookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public RFC2965DomainAttributeHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 46
        // Строковые константы: "Cookie", "Missing value for domain attri...", "Blank value for domain attribu..." и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.MalformedCookieException.<init>, java.lang.String.trim, java.lang.String.length, java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean domainMatch(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "."
        // Вызовы методов: java.lang.String.equals, java.lang.String.startsWith, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 176
        // Строковые константы: "Cookie", "Cookie origin", "Invalid cookie state: domain n..." и еще 18
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getHost, java.lang.String.toLowerCase, org.apache.http.cookie.Cookie.getDomain, org.apache.http.cookie.CookieRestrictionViolationException.<init> и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getHost, java.lang.String.toLowerCase, org.apache.http.cookie.Cookie.getDomain, org.apache.http.impl.cookie.RFC2965DomainAttributeHandler.domainMatch
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
