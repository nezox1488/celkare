package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/ProxyClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ProxyClient {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.HttpConnectionFactory connFactory;
    private final org.apache.http.config.ConnectionConfig connectionConfig;
    private final org.apache.http.client.config.RequestConfig requestConfig;
    private final org.apache.http.protocol.HttpProcessor httpProcessor;
    private final org.apache.http.protocol.HttpRequestExecutor requestExec;
    private final org.apache.http.impl.client.ProxyAuthenticationStrategy proxyAuthStrategy;
    private final org.apache.http.impl.auth.HttpAuthenticator authenticator;
    private final org.apache.http.auth.AuthState proxyAuthState;
    private final org.apache.http.auth.AuthSchemeRegistry authSchemeRegistry;
    private final org.apache.http.ConnectionReuseStrategy reuseStrategy;

    // ========== МЕТОДЫ ==========

    public ProxyClient(org.apache.http.conn.HttpConnectionFactory arg0, org.apache.http.config.ConnectionConfig arg1, org.apache.http.client.config.RequestConfig arg2) {
        // Байткод инструкций: 120
        // Строковые константы: "Basic", "Digest", "NTLM" и еще 2
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.protocol.RequestTargetHost.<init>, org.apache.http.client.protocol.RequestClientConnControl.<init>, org.apache.http.protocol.RequestUserAgent.<init>, org.apache.http.protocol.ImmutableHttpProcessor.<init> и другие...
        // Доступ к полям: org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.INSTANCE, org.apache.http.impl.client.ProxyClient.connFactory, org.apache.http.config.ConnectionConfig.DEFAULT, org.apache.http.impl.client.ProxyClient.connectionConfig, org.apache.http.client.config.RequestConfig.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ProxyClient(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.params.HttpParamConfig.getConnectionConfig, org.apache.http.client.params.HttpClientParamConfig.getRequestConfig, org.apache.http.impl.client.ProxyClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ProxyClient(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.ProxyClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ProxyClient() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.ProxyClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.params.BasicHttpParams.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.auth.AuthSchemeRegistry getAuthSchemeRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.ProxyClient.authSchemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket tunnel(org.apache.http.HttpHost arg0, org.apache.http.HttpHost arg1, org.apache.http.auth.Credentials arg2) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 245
        // Строковые константы: "Proxy host", "Target host", "Credentials" и еще 12
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpHost.getPort, org.apache.http.HttpHost.getHostName, org.apache.http.HttpHost.getSchemeName, org.apache.http.HttpHost.<init> и другие...
        // Доступ к полям: org.apache.http.impl.client.ProxyClient.requestConfig, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED, org.apache.http.conn.routing.RouteInfo$LayerType.PLAIN, org.apache.http.impl.client.ProxyClient.connFactory, org.apache.http.impl.client.ProxyClient.connectionConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
