package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BasicExpiresHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicExpiresHandler extends org.apache.http.impl.cookie.AbstractCookieAttributeHandler {

    // ========== ПОЛЯ ==========
    private final java.lang.String[] datepatterns;

    // ========== МЕТОДЫ ==========

    public BasicExpiresHandler(java.lang.String[] arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Array of date patterns"
        // Вызовы методов: org.apache.http.impl.cookie.AbstractCookieAttributeHandler.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.cookie.BasicExpiresHandler.datepatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 36
        // Строковые константы: "Cookie", "Missing value for expires attr...", "Unable to parse expires attrib..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.MalformedCookieException.<init>, org.apache.http.client.utils.DateUtils.parseDate, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.impl.cookie.BasicExpiresHandler.datepatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
