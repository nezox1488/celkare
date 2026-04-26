package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/NetscapeDomainHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NetscapeDomainHandler extends org.apache.http.impl.cookie.BasicDomainHandler {

    // ========== МЕТОДЫ ==========

    public NetscapeDomainHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.cookie.BasicDomainHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 63
        // Строковые константы: ".", ".", "Domain attribute "" и еще 4
        // Вызовы методов: org.apache.http.impl.cookie.BasicDomainHandler.validate, org.apache.http.cookie.CookieOrigin.getHost, org.apache.http.cookie.Cookie.getDomain, java.lang.String.contains, java.util.StringTokenizer.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isSpecialDomain(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Строковые константы: ".COM", ".EDU", ".NET" и еще 4
        // Вызовы методов: java.lang.String.toUpperCase, java.lang.String.endsWith
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getHost, org.apache.http.cookie.Cookie.getDomain, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
