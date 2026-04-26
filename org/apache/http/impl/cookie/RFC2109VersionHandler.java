package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2109VersionHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2109VersionHandler extends org.apache.http.impl.cookie.AbstractCookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public RFC2109VersionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.cookie.AbstractCookieAttributeHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 45
        // Строковые константы: "Cookie", "Missing value for version attr...", "Blank value for version attrib..." и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.MalformedCookieException.<init>, java.lang.String.trim, java.lang.String.length, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 14
        // Строковые константы: "Cookie", "Cookie version may not be nega..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.Cookie.getVersion, org.apache.http.cookie.CookieRestrictionViolationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
