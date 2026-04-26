package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/AutoRetryHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class AutoRetryHttpClient implements org.apache.http.client.HttpClient {

    // ========== ПОЛЯ ==========
    private final org.apache.http.client.HttpClient backend;
    private final org.apache.http.client.ServiceUnavailableRetryStrategy retryStrategy;
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public AutoRetryHttpClient(org.apache.http.client.HttpClient arg0, org.apache.http.client.ServiceUnavailableRetryStrategy arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "HttpClient", "ServiceUnavailableRetryStrateg..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.client.AutoRetryHttpClient.log, org.apache.http.impl.client.AutoRetryHttpClient.backend, org.apache.http.impl.client.AutoRetryHttpClient.retryStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AutoRetryHttpClient() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpClient.<init>, org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.<init>, org.apache.http.impl.client.AutoRetryHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AutoRetryHttpClient(org.apache.http.client.ServiceUnavailableRetryStrategy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpClient.<init>, org.apache.http.impl.client.AutoRetryHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AutoRetryHttpClient(org.apache.http.client.HttpClient arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.<init>, org.apache.http.impl.client.AutoRetryHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.AutoRetryHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AutoRetryHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.client.AutoRetryHttpClient.execute, org.apache.http.client.ResponseHandler.handleResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AutoRetryHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.client.methods.HttpUriRequest.getURI, java.net.URI.getHost, java.net.URI.getPort, java.net.URI.getScheme, org.apache.http.HttpHost.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.AutoRetryHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.client.AutoRetryHttpClient.execute, org.apache.http.client.ResponseHandler.handleResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 78
        // Строковые константы: "Wait for ", "I/O error consuming response c..."
        // Вызовы методов: org.apache.http.client.HttpClient.execute, org.apache.http.client.ServiceUnavailableRetryStrategy.retryRequest, org.apache.http.HttpResponse.getEntity, org.apache.http.util.EntityUtils.consume, org.apache.http.client.ServiceUnavailableRetryStrategy.getRetryInterval и другие...
        // Доступ к полям: org.apache.http.impl.client.AutoRetryHttpClient.backend, org.apache.http.impl.client.AutoRetryHttpClient.retryStrategy, org.apache.http.impl.client.AutoRetryHttpClient.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ClientConnectionManager getConnectionManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.HttpClient.getConnectionManager
        // Доступ к полям: org.apache.http.impl.client.AutoRetryHttpClient.backend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.HttpClient.getParams
        // Доступ к полям: org.apache.http.impl.client.AutoRetryHttpClient.backend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
