package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/RequestDefaultHeaders.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestDefaultHeaders implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final java.util.Collection defaultHeaders;

    // ========== МЕТОДЫ ==========

    public RequestDefaultHeaders(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.client.protocol.RequestDefaultHeaders.defaultHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RequestDefaultHeaders() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.protocol.RequestDefaultHeaders.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "HTTP request", "CONNECT", "http.default-headers"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.equalsIgnoreCase, org.apache.http.HttpRequest.getParams
        // Доступ к полям: org.apache.http.client.protocol.RequestDefaultHeaders.defaultHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
