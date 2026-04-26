package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/AbstractCookieSpec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractCookieSpec implements org.apache.http.cookie.CookieSpec {

    // ========== ПОЛЯ ==========
    private final java.util.Map attribHandlerMap;

    // ========== МЕТОДЫ ==========

    public AbstractCookieSpec() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.cookie.AbstractCookieSpec.attribHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerAttribHandler(java.lang.String arg0, org.apache.http.cookie.CookieAttributeHandler arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Attribute name", "Attribute handler"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.put
        // Доступ к полям: org.apache.http.impl.cookie.AbstractCookieSpec.attribHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.cookie.CookieAttributeHandler findAttribHandler(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.cookie.AbstractCookieSpec.attribHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.cookie.CookieAttributeHandler getAttribHandler(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Handler not registered for ", " attribute."
        // Вызовы методов: org.apache.http.impl.cookie.AbstractCookieSpec.findAttribHandler, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection getAttribHandlers() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.values
        // Доступ к полям: org.apache.http.impl.cookie.AbstractCookieSpec.attribHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
