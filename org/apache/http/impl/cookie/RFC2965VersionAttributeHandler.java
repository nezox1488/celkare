package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2965VersionAttributeHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2965VersionAttributeHandler implements org.apache.http.cookie.CookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public RFC2965VersionAttributeHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 37
        // Строковые константы: "Cookie", "Missing value for version attr...", "Invalid cookie version."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.MalformedCookieException.<init>, java.lang.Integer.parseInt, org.apache.http.cookie.SetCookie.setVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 22
        // Строковые константы: "Cookie", "version", "Violates RFC 2965. Version att..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.ClientCookie.containsAttribute, org.apache.http.cookie.CookieRestrictionViolationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
