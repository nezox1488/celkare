package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/CloseableHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class CloseableHttpClient implements org.apache.http.client.HttpClient, java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public CloseableHttpClient() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.CloseableHttpClient.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract org.apache.http.client.methods.CloseableHttpResponse doExecute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.doExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 11
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.CloseableHttpClient.determineTarget, org.apache.http.impl.client.CloseableHttpClient.doExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.http.HttpHost determineTarget(org.apache.http.client.methods.HttpUriRequest arg0) throws org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 28
        // Строковые константы: "URI does not specify a valid h..."
        // Вызовы методов: org.apache.http.client.methods.HttpUriRequest.getURI, java.net.URI.isAbsolute, org.apache.http.client.utils.URIUtils.extractHost, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.doExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.determineTarget, org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 62
        // Строковые константы: "Response handler", "Error consuming content after ..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.CloseableHttpClient.execute, org.apache.http.client.ResponseHandler.handleResponse, org.apache.http.HttpResponse.getEntity, org.apache.http.util.EntityUtils.consume и другие...
        // Доступ к полям: org.apache.http.impl.client.CloseableHttpClient.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
