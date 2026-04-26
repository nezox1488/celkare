package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/RequestUserAgent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestUserAgent implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final java.lang.String userAgent;

    // ========== МЕТОДЫ ==========

    public RequestUserAgent(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.protocol.RequestUserAgent.userAgent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RequestUserAgent() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.RequestUserAgent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "HTTP request", "User-Agent", "http.useragent" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.containsHeader, org.apache.http.HttpRequest.getParams, org.apache.http.params.HttpParams.getParameter, org.apache.http.HttpRequest.addHeader
        // Доступ к полям: org.apache.http.protocol.RequestUserAgent.userAgent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
