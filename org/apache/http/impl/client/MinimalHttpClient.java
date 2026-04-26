package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/MinimalHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class MinimalHttpClient extends org.apache.http.impl.client.CloseableHttpClient {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.HttpClientConnectionManager connManager;
    private final org.apache.http.impl.execchain.MinimalClientExec requestExecutor;
    private final org.apache.http.params.HttpParams params;

    // ========== МЕТОДЫ ==========

    public MinimalHttpClient(org.apache.http.conn.HttpClientConnectionManager arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "HTTP connection manager"
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.<init>, org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpRequestExecutor.<init>, org.apache.http.impl.execchain.MinimalClientExec.<init>, org.apache.http.params.BasicHttpParams.<init>
        // Доступ к полям: org.apache.http.impl.client.MinimalHttpClient.connManager, org.apache.http.impl.DefaultConnectionReuseStrategy.INSTANCE, org.apache.http.impl.client.DefaultConnectionKeepAliveStrategy.INSTANCE, org.apache.http.impl.client.MinimalHttpClient.requestExecutor, org.apache.http.impl.client.MinimalHttpClient.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.client.methods.CloseableHttpResponse doExecute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 68
        // Строковые константы: "Target host", "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.methods.HttpRequestWrapper.wrap, org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.conn.routing.HttpRoute.<init> и другие...
        // Доступ к полям: org.apache.http.impl.client.MinimalHttpClient.requestExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.MinimalHttpClient.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.HttpClientConnectionManager.shutdown
        // Доступ к полям: org.apache.http.impl.client.MinimalHttpClient.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ClientConnectionManager getConnectionManager() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.MinimalHttpClient$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.http.conn.HttpClientConnectionManager access$000(org.apache.http.impl.client.MinimalHttpClient arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.MinimalHttpClient.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
