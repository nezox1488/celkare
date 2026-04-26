package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BasicPathHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicPathHandler implements org.apache.http.cookie.CookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public BasicPathHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 15
        // Строковые константы: "Cookie", "/"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.TextUtils.isBlank, org.apache.http.cookie.SetCookie.setPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 27
        // Строковые константы: "Illegal path attribute "", "". Path of origin: "", """
        // Вызовы методов: org.apache.http.impl.cookie.BasicPathHandler.match, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.cookie.Cookie.getPath, org.apache.http.cookie.CookieOrigin.getPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Cookie", "Cookie origin", "/" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getPath, org.apache.http.cookie.Cookie.getPath, java.lang.String.length, java.lang.String.endsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
