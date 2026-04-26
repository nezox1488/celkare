package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/PublicSuffixFilter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class PublicSuffixFilter implements org.apache.http.cookie.CookieAttributeHandler {

    // ========== ПОЛЯ ==========
    private final org.apache.http.cookie.CookieAttributeHandler wrapped;
    private java.util.Set exceptions;
    private java.util.Set suffixes;

    // ========== МЕТОДЫ ==========

    public PublicSuffixFilter(org.apache.http.cookie.CookieAttributeHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPublicSuffixes(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.HashSet.<init>
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.suffixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setExceptions(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.HashSet.<init>
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.cookie.PublicSuffixFilter.isForPublicSuffix, org.apache.http.cookie.CookieAttributeHandler.match
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.cookie.CookieAttributeHandler.parse
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.cookie.CookieAttributeHandler.validate
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isForPublicSuffix(org.apache.http.cookie.Cookie arg0) {
        // Байткод инструкций: 75
        // Строковые константы: ".", "*.", "*"
        // Вызовы методов: org.apache.http.cookie.Cookie.getDomain, java.lang.String.startsWith, java.lang.String.substring, org.apache.http.client.utils.Punycode.toUnicode, java.util.Set.contains и другие...
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixFilter.exceptions, org.apache.http.impl.cookie.PublicSuffixFilter.suffixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
