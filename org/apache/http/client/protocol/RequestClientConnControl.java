package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/RequestClientConnControl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestClientConnControl implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private static final java.lang.String PROXY_CONN_DIRECTIVE = "Proxy-Connection";

    // ========== МЕТОДЫ ==========

    public RequestClientConnControl() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.client.protocol.RequestClientConnControl.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 66
        // Строковые константы: "HTTP request", "CONNECT", "Proxy-Connection" и еще 8
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.equalsIgnoreCase, org.apache.http.HttpRequest.setHeader и другие...
        // Доступ к полям: org.apache.http.client.protocol.RequestClientConnControl.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
