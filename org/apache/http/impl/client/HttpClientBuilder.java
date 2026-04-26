package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/HttpClientBuilder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpClientBuilder {

    // ========== ПОЛЯ ==========
    private org.apache.http.protocol.HttpRequestExecutor requestExec;
    private org.apache.http.conn.ssl.X509HostnameVerifier hostnameVerifier;
    private org.apache.http.conn.socket.LayeredConnectionSocketFactory sslSocketFactory;
    private javax.net.ssl.SSLContext sslcontext;
    private org.apache.http.conn.HttpClientConnectionManager connManager;
    private org.apache.http.conn.SchemePortResolver schemePortResolver;
    private org.apache.http.ConnectionReuseStrategy reuseStrategy;
    private org.apache.http.conn.ConnectionKeepAliveStrategy keepAliveStrategy;
    private org.apache.http.client.AuthenticationStrategy targetAuthStrategy;
    private org.apache.http.client.AuthenticationStrategy proxyAuthStrategy;
    private org.apache.http.client.UserTokenHandler userTokenHandler;
    private org.apache.http.protocol.HttpProcessor httpprocessor;
    private java.util.LinkedList requestFirst;
    private java.util.LinkedList requestLast;
    private java.util.LinkedList responseFirst;
    private java.util.LinkedList responseLast;
    private org.apache.http.client.HttpRequestRetryHandler retryHandler;
    private org.apache.http.conn.routing.HttpRoutePlanner routePlanner;
    private org.apache.http.client.RedirectStrategy redirectStrategy;
    private org.apache.http.client.ConnectionBackoffStrategy connectionBackoffStrategy;
    private org.apache.http.client.BackoffManager backoffManager;
    private org.apache.http.client.ServiceUnavailableRetryStrategy serviceUnavailStrategy;
    private org.apache.http.config.Lookup authSchemeRegistry;
    private org.apache.http.config.Lookup cookieSpecRegistry;
    private org.apache.http.client.CookieStore cookieStore;
    private org.apache.http.client.CredentialsProvider credentialsProvider;
    private java.lang.String userAgent;
    private org.apache.http.HttpHost proxy;
    private java.util.Collection defaultHeaders;
    private org.apache.http.config.SocketConfig defaultSocketConfig;
    private org.apache.http.config.ConnectionConfig defaultConnectionConfig;
    private org.apache.http.client.config.RequestConfig defaultRequestConfig;
    private boolean systemProperties;
    private boolean redirectHandlingDisabled;
    private boolean automaticRetriesDisabled;
    private boolean contentCompressionDisabled;
    private boolean cookieManagementDisabled;
    private boolean authCachingDisabled;
    private boolean connectionStateDisabled;
    private int maxConnTotal;
    private int maxConnPerRoute;
    private java.util.List closeables;
    static final java.lang.String DEFAULT_USER_AGENT;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.impl.client.HttpClientBuilder create() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.HttpClientBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected HttpClientBuilder() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.maxConnTotal, org.apache.http.impl.client.HttpClientBuilder.maxConnPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.impl.client.HttpClientBuilder setRequestExecutor(org.apache.http.protocol.HttpRequestExecutor arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.requestExec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setHostnameVerifier(org.apache.http.conn.ssl.X509HostnameVerifier arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setSslcontext(javax.net.ssl.SSLContext arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.sslcontext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setSSLSocketFactory(org.apache.http.conn.socket.LayeredConnectionSocketFactory arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.sslSocketFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setMaxConnTotal(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.maxConnTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setMaxConnPerRoute(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.maxConnPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultSocketConfig(org.apache.http.config.SocketConfig arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.defaultSocketConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultConnectionConfig(org.apache.http.config.ConnectionConfig arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.defaultConnectionConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setConnectionManager(org.apache.http.conn.HttpClientConnectionManager arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setConnectionReuseStrategy(org.apache.http.ConnectionReuseStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.reuseStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setKeepAliveStrategy(org.apache.http.conn.ConnectionKeepAliveStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.keepAliveStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setTargetAuthenticationStrategy(org.apache.http.client.AuthenticationStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.targetAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setProxyAuthenticationStrategy(org.apache.http.client.AuthenticationStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setUserTokenHandler(org.apache.http.client.UserTokenHandler arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.userTokenHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder disableConnectionState() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.connectionStateDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setSchemePortResolver(org.apache.http.conn.SchemePortResolver arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.schemePortResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setUserAgent(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.userAgent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultHeaders(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.defaultHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder addInterceptorFirst(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.addFirst
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.responseFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder addInterceptorLast(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.addLast
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.responseLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder addInterceptorFirst(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.addFirst
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.requestFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder addInterceptorLast(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.addLast
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.requestLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder disableCookieManagement() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.cookieManagementDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder disableContentCompression() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.contentCompressionDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder disableAuthCaching() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.authCachingDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setHttpProcessor(org.apache.http.protocol.HttpProcessor arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.httpprocessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setRetryHandler(org.apache.http.client.HttpRequestRetryHandler arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.retryHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder disableAutomaticRetries() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.automaticRetriesDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setProxy(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setRoutePlanner(org.apache.http.conn.routing.HttpRoutePlanner arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.routePlanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setRedirectStrategy(org.apache.http.client.RedirectStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.redirectStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder disableRedirectHandling() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.redirectHandlingDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setConnectionBackoffStrategy(org.apache.http.client.ConnectionBackoffStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.connectionBackoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setBackoffManager(org.apache.http.client.BackoffManager arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.backoffManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setServiceUnavailableRetryStrategy(org.apache.http.client.ServiceUnavailableRetryStrategy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.serviceUnavailStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultCookieStore(org.apache.http.client.CookieStore arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.cookieStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultCredentialsProvider(org.apache.http.client.CredentialsProvider arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.credentialsProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultAuthSchemeRegistry(org.apache.http.config.Lookup arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.authSchemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultCookieSpecRegistry(org.apache.http.config.Lookup arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.cookieSpecRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder setDefaultRequestConfig(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.defaultRequestConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.client.HttpClientBuilder useSystemProperties() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.systemProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.execchain.ClientExecChain decorateMainExec(org.apache.http.impl.execchain.ClientExecChain arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.execchain.ClientExecChain decorateProtocolExec(org.apache.http.impl.execchain.ClientExecChain arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addCloseable(java.io.Closeable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.closeables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String[] split(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: " *, *"
        // Вызовы методов: org.apache.http.util.TextUtils.isBlank, java.lang.String.split
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.impl.client.CloseableHttpClient build() {
        // Байткод инструкций: 705
        // Строковые константы: "https.protocols", "https.cipherSuites", "http" и еще 22
        // Вызовы методов: org.apache.http.protocol.HttpRequestExecutor.<init>, java.lang.System.getProperty, org.apache.http.impl.client.HttpClientBuilder.split, org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>, javax.net.ssl.SSLSocketFactory.getDefault и другие...
        // Доступ к полям: org.apache.http.impl.client.HttpClientBuilder.requestExec, org.apache.http.impl.client.HttpClientBuilder.connManager, org.apache.http.impl.client.HttpClientBuilder.sslSocketFactory, org.apache.http.impl.client.HttpClientBuilder.systemProperties, org.apache.http.impl.client.HttpClientBuilder.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
