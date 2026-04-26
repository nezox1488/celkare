package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/UriHttpRequestHandlerMapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class UriHttpRequestHandlerMapper implements org.apache.http.protocol.HttpRequestHandlerMapper {

    // ========== ПОЛЯ ==========
    private final org.apache.http.protocol.UriPatternMatcher matcher;

    // ========== МЕТОДЫ ==========

    protected UriHttpRequestHandlerMapper(org.apache.http.protocol.UriPatternMatcher arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Pattern matcher"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.protocol.UriHttpRequestHandlerMapper.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UriHttpRequestHandlerMapper() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.protocol.UriPatternMatcher.<init>, org.apache.http.protocol.UriHttpRequestHandlerMapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.lang.String arg0, org.apache.http.protocol.HttpRequestHandler arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Pattern", "Handler"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.UriPatternMatcher.register
        // Доступ к полям: org.apache.http.protocol.UriHttpRequestHandlerMapper.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unregister(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.UriPatternMatcher.unregister
        // Доступ к полям: org.apache.http.protocol.UriHttpRequestHandlerMapper.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getRequestPath(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "?", "#"
        // Вызовы методов: org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getUri, java.lang.String.indexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpRequestHandler lookup(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.UriHttpRequestHandlerMapper.getRequestPath, org.apache.http.protocol.UriPatternMatcher.lookup
        // Доступ к полям: org.apache.http.protocol.UriHttpRequestHandlerMapper.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
