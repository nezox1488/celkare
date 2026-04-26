package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/RequestAddCookies.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestAddCookies implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public RequestAddCookies() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.client.protocol.RequestAddCookies.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 337
        // Строковые константы: "HTTP request", "HTTP context", "CONNECT" и еще 14
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.equalsIgnoreCase, org.apache.http.client.protocol.HttpClientContext.adapt и другие...
        // Доступ к полям: org.apache.http.client.protocol.RequestAddCookies.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
