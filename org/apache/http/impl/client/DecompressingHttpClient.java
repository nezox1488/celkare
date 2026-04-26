package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DecompressingHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DecompressingHttpClient implements org.apache.http.client.HttpClient {

    // ========== ПОЛЯ ==========
    private final org.apache.http.client.HttpClient backend;
    private final org.apache.http.HttpRequestInterceptor acceptEncodingInterceptor;
    private final org.apache.http.HttpResponseInterceptor contentEncodingInterceptor;

    // ========== МЕТОДЫ ==========

    public DecompressingHttpClient() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpClient.<init>, org.apache.http.impl.client.DecompressingHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DecompressingHttpClient(org.apache.http.client.HttpClient arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.client.protocol.RequestAcceptEncoding.<init>, org.apache.http.client.protocol.ResponseContentEncoding.<init>, org.apache.http.impl.client.DecompressingHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DecompressingHttpClient(org.apache.http.client.HttpClient arg0, org.apache.http.HttpRequestInterceptor arg1, org.apache.http.HttpResponseInterceptor arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.client.DecompressingHttpClient.backend, org.apache.http.impl.client.DecompressingHttpClient.acceptEncodingInterceptor, org.apache.http.impl.client.DecompressingHttpClient.contentEncodingInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.HttpClient.getParams
        // Доступ к полям: org.apache.http.impl.client.DecompressingHttpClient.backend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ClientConnectionManager getConnectionManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.HttpClient.getConnectionManager
        // Доступ к полям: org.apache.http.impl.client.DecompressingHttpClient.backend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.getHttpHost, org.apache.http.impl.client.DecompressingHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.HttpClient getHttpClient() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.DecompressingHttpClient.backend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.HttpHost getHttpHost(org.apache.http.client.methods.HttpUriRequest arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.methods.HttpUriRequest.getURI, org.apache.http.client.utils.URIUtils.extractHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.getHttpHost, org.apache.http.impl.client.DecompressingHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 93
        // Строковые константы: "http.client.response.uncompres...", "Content-Length", "Content-Encoding" и еще 1
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.impl.client.EntityEnclosingRequestWrapper.<init>, org.apache.http.impl.client.RequestWrapper.<init>, org.apache.http.HttpRequestInterceptor.process, org.apache.http.client.HttpClient.execute и другие...
        // Доступ к полям: org.apache.http.impl.client.DecompressingHttpClient.acceptEncodingInterceptor, org.apache.http.impl.client.DecompressingHttpClient.backend, org.apache.http.impl.client.DecompressingHttpClient.contentEncodingInterceptor, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.getHttpHost, org.apache.http.impl.client.DecompressingHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.getHttpHost, org.apache.http.impl.client.DecompressingHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.http.impl.client.DecompressingHttpClient.execute, org.apache.http.client.ResponseHandler.handleResponse, org.apache.http.HttpResponse.getEntity, org.apache.http.util.EntityUtils.consume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
