package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpRequestHandlerRegistry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpRequestHandlerRegistry implements org.apache.http.protocol.HttpRequestHandlerResolver {

    // ========== ПОЛЯ ==========
    private final org.apache.http.protocol.UriPatternMatcher matcher;

    // ========== МЕТОДЫ ==========

    public HttpRequestHandlerRegistry() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.protocol.UriPatternMatcher.<init>
        // Доступ к полям: org.apache.http.protocol.HttpRequestHandlerRegistry.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.lang.String arg0, org.apache.http.protocol.HttpRequestHandler arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "URI request pattern", "Request handler"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.UriPatternMatcher.register
        // Доступ к полям: org.apache.http.protocol.HttpRequestHandlerRegistry.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unregister(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.UriPatternMatcher.unregister
        // Доступ к полям: org.apache.http.protocol.HttpRequestHandlerRegistry.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHandlers(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.UriPatternMatcher.setObjects
        // Доступ к полям: org.apache.http.protocol.HttpRequestHandlerRegistry.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getHandlers() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.UriPatternMatcher.getObjects
        // Доступ к полям: org.apache.http.protocol.HttpRequestHandlerRegistry.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpRequestHandler lookup(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.protocol.UriPatternMatcher.lookup
        // Доступ к полям: org.apache.http.protocol.HttpRequestHandlerRegistry.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
