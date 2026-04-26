package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/StandardHttpRequestRetryHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class StandardHttpRequestRetryHandler extends org.apache.http.impl.client.DefaultHttpRequestRetryHandler {

    // ========== ПОЛЯ ==========
    private final java.util.Map idempotentMethods;

    // ========== МЕТОДЫ ==========

    public StandardHttpRequestRetryHandler(int arg0, boolean arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "GET", "HEAD", "PUT" и еще 3
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.util.Map.put
        // Доступ к полям: org.apache.http.impl.client.StandardHttpRequestRetryHandler.idempotentMethods, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StandardHttpRequestRetryHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.StandardHttpRequestRetryHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean handleAsIdempotent(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.toUpperCase, java.util.Map.get, java.lang.Boolean.booleanValue
        // Доступ к полям: java.util.Locale.US, org.apache.http.impl.client.StandardHttpRequestRetryHandler.idempotentMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
