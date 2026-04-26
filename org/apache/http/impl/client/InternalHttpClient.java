package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/InternalHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class InternalHttpClient extends org.apache.http.impl.client.CloseableHttpClient {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.execchain.ClientExecChain execChain;
    private final org.apache.http.conn.HttpClientConnectionManager connManager;
    private final org.apache.http.conn.routing.HttpRoutePlanner routePlanner;
    private final org.apache.http.config.Lookup cookieSpecRegistry;
    private final org.apache.http.config.Lookup authSchemeRegistry;
    private final org.apache.http.client.CookieStore cookieStore;
    private final org.apache.http.client.CredentialsProvider credentialsProvider;
    private final org.apache.http.client.config.RequestConfig defaultConfig;
    private final java.util.List closeables;

    // ========== МЕТОДЫ ==========

    public InternalHttpClient(org.apache.http.impl.execchain.ClientExecChain arg0, org.apache.http.conn.HttpClientConnectionManager arg1, org.apache.http.conn.routing.HttpRoutePlanner arg2, org.apache.http.config.Lookup arg3, org.apache.http.config.Lookup arg4, org.apache.http.client.CookieStore arg5, org.apache.http.client.CredentialsProvider arg6, org.apache.http.client.config.RequestConfig arg7, java.util.List arg8) {
        // Байткод инструкций: 47
        // Строковые константы: "HTTP client exec chain", "HTTP connection manager", "HTTP route planner"
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient.log, org.apache.http.impl.client.InternalHttpClient.execChain, org.apache.http.impl.client.InternalHttpClient.connManager, org.apache.http.impl.client.InternalHttpClient.routePlanner, org.apache.http.impl.client.InternalHttpClient.cookieSpecRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.conn.routing.HttpRoute determineRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 21
        // Строковые константы: "http.default-host", "Target host"
        // Вызовы методов: org.apache.http.HttpRequest.getParams, org.apache.http.params.HttpParams.getParameter, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.HttpRoutePlanner.determineRoute
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient.routePlanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setupContext(org.apache.http.client.protocol.HttpClientContext arg0) {
        // Байткод инструкций: 73
        // Строковые константы: "http.auth.target-scope", "http.auth.target-scope", "http.auth.proxy-scope" и еще 11
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute, org.apache.http.auth.AuthState.<init>, org.apache.http.client.protocol.HttpClientContext.setAttribute и другие...
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient.authSchemeRegistry, org.apache.http.impl.client.InternalHttpClient.cookieSpecRegistry, org.apache.http.impl.client.InternalHttpClient.cookieStore, org.apache.http.impl.client.InternalHttpClient.credentialsProvider, org.apache.http.impl.client.InternalHttpClient.defaultConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.client.methods.CloseableHttpResponse doExecute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 90
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.methods.HttpRequestWrapper.wrap, org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.client.methods.Configurable.getConfig и другие...
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient.execChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.http.conn.HttpClientConnectionManager.shutdown, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.io.Closeable.close
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient.connManager, org.apache.http.impl.client.InternalHttpClient.closeables, org.apache.http.impl.client.InternalHttpClient.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ClientConnectionManager getConnectionManager() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.InternalHttpClient$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.http.conn.HttpClientConnectionManager access$000(org.apache.http.impl.client.InternalHttpClient arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
