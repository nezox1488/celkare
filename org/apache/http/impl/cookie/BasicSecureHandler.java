package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BasicSecureHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicSecureHandler extends org.apache.http.impl.cookie.AbstractCookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public BasicSecureHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.cookie.AbstractCookieAttributeHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 8
        // Строковые константы: "Cookie"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.SetCookie.setSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.Cookie.isSecure, org.apache.http.cookie.CookieOrigin.isSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
