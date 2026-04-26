package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/DefaultedHttpContext.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class DefaultedHttpContext implements org.apache.http.protocol.HttpContext {

    // ========== ПОЛЯ ==========
    private final org.apache.http.protocol.HttpContext local;
    private final org.apache.http.protocol.HttpContext defaults;

    // ========== МЕТОДЫ ==========

    public DefaultedHttpContext(org.apache.http.protocol.HttpContext arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "HTTP context"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.protocol.DefaultedHttpContext.local, org.apache.http.protocol.DefaultedHttpContext.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute
        // Доступ к полям: org.apache.http.protocol.DefaultedHttpContext.local, org.apache.http.protocol.DefaultedHttpContext.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.HttpContext.removeAttribute
        // Доступ к полям: org.apache.http.protocol.DefaultedHttpContext.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute
        // Доступ к полям: org.apache.http.protocol.DefaultedHttpContext.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.protocol.HttpContext getDefaults() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.protocol.DefaultedHttpContext.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 25
        // Строковые константы: "[local: ", "defaults: ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.protocol.DefaultedHttpContext.local, org.apache.http.protocol.DefaultedHttpContext.defaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
