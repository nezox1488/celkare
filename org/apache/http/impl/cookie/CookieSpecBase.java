package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/CookieSpecBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class CookieSpecBase extends org.apache.http.impl.cookie.AbstractCookieSpec {

    // ========== МЕТОДЫ ==========

    public CookieSpecBase() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.cookie.AbstractCookieSpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static java.lang.String getDefaultPath(org.apache.http.cookie.CookieOrigin arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.cookie.CookieOrigin.getPath, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.String getDefaultDomain(org.apache.http.cookie.CookieOrigin arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.cookie.CookieOrigin.getHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List parse(org.apache.http.HeaderElement[] arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 102
        // Строковые константы: "Cookie name may not be empty"
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.http.HeaderElement.getName, org.apache.http.HeaderElement.getValue, java.lang.String.length, org.apache.http.cookie.MalformedCookieException.<init> и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 27
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.cookie.CookieSpecBase.getAttribHandlers, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.cookie.CookieSpecBase.getAttribHandlers, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
