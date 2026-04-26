package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/AbstractHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpClient extends org.apache.http.impl.client.CloseableHttpClient {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private org.apache.http.params.HttpParams defaultParams;
    private org.apache.http.protocol.HttpRequestExecutor requestExec;
    private org.apache.http.conn.ClientConnectionManager connManager;
    private org.apache.http.ConnectionReuseStrategy reuseStrategy;
    private org.apache.http.conn.ConnectionKeepAliveStrategy keepAliveStrategy;
    private org.apache.http.cookie.CookieSpecRegistry supportedCookieSpecs;
    private org.apache.http.auth.AuthSchemeRegistry supportedAuthSchemes;
    private org.apache.http.protocol.BasicHttpProcessor mutableProcessor;
    private org.apache.http.protocol.ImmutableHttpProcessor protocolProcessor;
    private org.apache.http.client.HttpRequestRetryHandler retryHandler;
    private org.apache.http.client.RedirectStrategy redirectStrategy;
    private org.apache.http.client.AuthenticationStrategy targetAuthStrategy;
    private org.apache.http.client.AuthenticationStrategy proxyAuthStrategy;
    private org.apache.http.client.CookieStore cookieStore;
    private org.apache.http.client.CredentialsProvider credsProvider;
    private org.apache.http.conn.routing.HttpRoutePlanner routePlanner;
    private org.apache.http.client.UserTokenHandler userTokenHandler;
    private org.apache.http.client.ConnectionBackoffStrategy connectionBackoffStrategy;
    private org.apache.http.client.BackoffManager backoffManager;

    // ========== МЕТОДЫ ==========

    protected AbstractHttpClient(org.apache.http.conn.ClientConnectionManager arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.client.CloseableHttpClient.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.log, org.apache.http.impl.client.AbstractHttpClient.defaultParams, org.apache.http.impl.client.AbstractHttpClient.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract org.apache.http.params.HttpParams createHttpParams();

    protected abstract org.apache.http.protocol.BasicHttpProcessor createHttpProcessor();

    protected org.apache.http.protocol.HttpContext createHttpContext() {
        // Байткод инструкций: 32
        // Строковые константы: "http.scheme-registry", "http.authscheme-registry", "http.cookiespec-registry" и еще 2
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.impl.client.AbstractHttpClient.getConnectionManager, org.apache.http.conn.ClientConnectionManager.getSchemeRegistry, org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.impl.client.AbstractHttpClient.getAuthSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.ClientConnectionManager createClientConnectionManager() {
        // Байткод инструкций: 74
        // Строковые константы: "http.connection-manager.factor...", "Invalid class name: "
        // Вызовы методов: org.apache.http.impl.conn.SchemeRegistryFactory.createDefault, org.apache.http.impl.client.AbstractHttpClient.getParams, org.apache.http.params.HttpParams.getParameter, java.lang.Class.forName, java.lang.Class.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.auth.AuthSchemeRegistry createAuthSchemeRegistry() {
        // Байткод инструкций: 36
        // Строковые константы: "Basic", "Digest", "NTLM" и еще 2
        // Вызовы методов: org.apache.http.auth.AuthSchemeRegistry.<init>, org.apache.http.impl.auth.BasicSchemeFactory.<init>, org.apache.http.auth.AuthSchemeRegistry.register, org.apache.http.impl.auth.DigestSchemeFactory.<init>, org.apache.http.impl.auth.NTLMSchemeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.cookie.CookieSpecRegistry createCookieSpecRegistry() {
        // Байткод инструкций: 42
        // Строковые константы: "best-match", "compatibility", "netscape" и еще 3
        // Вызовы методов: org.apache.http.cookie.CookieSpecRegistry.<init>, org.apache.http.impl.cookie.BestMatchSpecFactory.<init>, org.apache.http.cookie.CookieSpecRegistry.register, org.apache.http.impl.cookie.BrowserCompatSpecFactory.<init>, org.apache.http.impl.cookie.NetscapeDraftSpecFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.protocol.HttpRequestExecutor createRequestExecutor() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpRequestExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.ConnectionReuseStrategy createConnectionReuseStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.DefaultConnectionReuseStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.ConnectionKeepAliveStrategy createConnectionKeepAliveStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.DefaultConnectionKeepAliveStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.HttpRequestRetryHandler createHttpRequestRetryHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.RedirectHandler createRedirectHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.DefaultRedirectHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.AuthenticationStrategy createTargetAuthenticationStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.TargetAuthenticationStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.AuthenticationHandler createTargetAuthenticationHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.DefaultTargetAuthenticationHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.AuthenticationStrategy createProxyAuthenticationStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.ProxyAuthenticationStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.AuthenticationHandler createProxyAuthenticationHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.DefaultProxyAuthenticationHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.CookieStore createCookieStore() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.BasicCookieStore.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.CredentialsProvider createCredentialsProvider() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.BasicCredentialsProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.routing.HttpRoutePlanner createHttpRoutePlanner() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getConnectionManager, org.apache.http.conn.ClientConnectionManager.getSchemeRegistry, org.apache.http.impl.conn.DefaultHttpRoutePlanner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.UserTokenHandler createUserTokenHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.DefaultUserTokenHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createHttpParams
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.defaultParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setParams(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.defaultParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.conn.ClientConnectionManager getConnectionManager() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createClientConnectionManager
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized org.apache.http.protocol.HttpRequestExecutor getRequestExecutor() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createRequestExecutor
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.requestExec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized org.apache.http.auth.AuthSchemeRegistry getAuthSchemes() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createAuthSchemeRegistry
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.supportedAuthSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setAuthSchemes(org.apache.http.auth.AuthSchemeRegistry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.supportedAuthSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.ConnectionBackoffStrategy getConnectionBackoffStrategy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.connectionBackoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setConnectionBackoffStrategy(org.apache.http.client.ConnectionBackoffStrategy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.connectionBackoffStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.cookie.CookieSpecRegistry getCookieSpecs() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createCookieSpecRegistry
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.supportedCookieSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized org.apache.http.client.BackoffManager getBackoffManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.backoffManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setBackoffManager(org.apache.http.client.BackoffManager arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.backoffManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setCookieSpecs(org.apache.http.cookie.CookieSpecRegistry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.supportedCookieSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.ConnectionReuseStrategy getConnectionReuseStrategy() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createConnectionReuseStrategy
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.reuseStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setReuseStrategy(org.apache.http.ConnectionReuseStrategy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.reuseStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.conn.ConnectionKeepAliveStrategy getConnectionKeepAliveStrategy() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createConnectionKeepAliveStrategy
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.keepAliveStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setKeepAliveStrategy(org.apache.http.conn.ConnectionKeepAliveStrategy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.keepAliveStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.HttpRequestRetryHandler getHttpRequestRetryHandler() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createHttpRequestRetryHandler
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.retryHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setHttpRequestRetryHandler(org.apache.http.client.HttpRequestRetryHandler arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.retryHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.RedirectHandler getRedirectHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createRedirectHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setRedirectHandler(org.apache.http.client.RedirectHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.<init>
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.redirectStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.RedirectStrategy getRedirectStrategy() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.client.DefaultRedirectStrategy.<init>
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.redirectStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setRedirectStrategy(org.apache.http.client.RedirectStrategy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.redirectStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.AuthenticationHandler getTargetAuthenticationHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createTargetAuthenticationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setTargetAuthenticationHandler(org.apache.http.client.AuthenticationHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyAdaptor.<init>
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.targetAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.AuthenticationStrategy getTargetAuthenticationStrategy() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createTargetAuthenticationStrategy
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.targetAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setTargetAuthenticationStrategy(org.apache.http.client.AuthenticationStrategy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.targetAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.AuthenticationHandler getProxyAuthenticationHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createProxyAuthenticationHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setProxyAuthenticationHandler(org.apache.http.client.AuthenticationHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyAdaptor.<init>
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.AuthenticationStrategy getProxyAuthenticationStrategy() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createProxyAuthenticationStrategy
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setProxyAuthenticationStrategy(org.apache.http.client.AuthenticationStrategy arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.CookieStore getCookieStore() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createCookieStore
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.cookieStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setCookieStore(org.apache.http.client.CookieStore arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.cookieStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.CredentialsProvider getCredentialsProvider() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createCredentialsProvider
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.credsProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setCredentialsProvider(org.apache.http.client.CredentialsProvider arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.credsProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.conn.routing.HttpRoutePlanner getRoutePlanner() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createHttpRoutePlanner
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.routePlanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setRoutePlanner(org.apache.http.conn.routing.HttpRoutePlanner arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.routePlanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized org.apache.http.client.UserTokenHandler getUserTokenHandler() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createUserTokenHandler
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.userTokenHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setUserTokenHandler(org.apache.http.client.UserTokenHandler arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.userTokenHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final synchronized org.apache.http.protocol.BasicHttpProcessor getHttpProcessor() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.createHttpProcessor
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.mutableProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized org.apache.http.protocol.HttpProcessor getProtocolProcessor() {
        // Байткод инструкций: 59
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.getRequestInterceptorCount, org.apache.http.protocol.BasicHttpProcessor.getRequestInterceptor, org.apache.http.protocol.BasicHttpProcessor.getResponseInterceptorCount, org.apache.http.protocol.BasicHttpProcessor.getResponseInterceptor и другие...
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized int getResponseInterceptorCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.getResponseInterceptorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized org.apache.http.HttpResponseInterceptor getResponseInterceptor(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.getResponseInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized org.apache.http.HttpRequestInterceptor getRequestInterceptor(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.getRequestInterceptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized int getRequestInterceptorCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.getRequestInterceptorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void addResponseInterceptor(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.addInterceptor
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addResponseInterceptor(org.apache.http.HttpResponseInterceptor arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.addInterceptor
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void clearResponseInterceptors() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.clearResponseInterceptors
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void removeResponseInterceptorByClass(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.removeResponseInterceptorByClass
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addRequestInterceptor(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.addInterceptor
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addRequestInterceptor(org.apache.http.HttpRequestInterceptor arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.addInterceptor
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void clearRequestInterceptors() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.clearRequestInterceptors
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void removeRequestInterceptorByClass(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getHttpProcessor, org.apache.http.protocol.BasicHttpProcessor.removeRequestInterceptorByClass
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.protocolProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final org.apache.http.client.methods.CloseableHttpResponse doExecute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException {
        // Байткод инструкций: 200
        // Строковые константы: "HTTP request", "http.request-config", "http.default-host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.AbstractHttpClient.createHttpContext, org.apache.http.protocol.DefaultedHttpContext.<init>, org.apache.http.impl.client.AbstractHttpClient.determineParams, org.apache.http.client.params.HttpClientParamConfig.getRequestConfig и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.RequestDirector createClientRequestDirector(org.apache.http.protocol.HttpRequestExecutor arg0, org.apache.http.conn.ClientConnectionManager arg1, org.apache.http.ConnectionReuseStrategy arg2, org.apache.http.conn.ConnectionKeepAliveStrategy arg3, org.apache.http.conn.routing.HttpRoutePlanner arg4, org.apache.http.protocol.HttpProcessor arg5, org.apache.http.client.HttpRequestRetryHandler arg6, org.apache.http.client.RedirectHandler arg7, org.apache.http.client.AuthenticationHandler arg8, org.apache.http.client.AuthenticationHandler arg9, org.apache.http.client.UserTokenHandler arg10, org.apache.http.params.HttpParams arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.client.DefaultRequestDirector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.RequestDirector createClientRequestDirector(org.apache.http.protocol.HttpRequestExecutor arg0, org.apache.http.conn.ClientConnectionManager arg1, org.apache.http.ConnectionReuseStrategy arg2, org.apache.http.conn.ConnectionKeepAliveStrategy arg3, org.apache.http.conn.routing.HttpRoutePlanner arg4, org.apache.http.protocol.HttpProcessor arg5, org.apache.http.client.HttpRequestRetryHandler arg6, org.apache.http.client.RedirectStrategy arg7, org.apache.http.client.AuthenticationHandler arg8, org.apache.http.client.AuthenticationHandler arg9, org.apache.http.client.UserTokenHandler arg10, org.apache.http.params.HttpParams arg11) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.client.DefaultRequestDirector.<init>
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.client.RequestDirector createClientRequestDirector(org.apache.http.protocol.HttpRequestExecutor arg0, org.apache.http.conn.ClientConnectionManager arg1, org.apache.http.ConnectionReuseStrategy arg2, org.apache.http.conn.ConnectionKeepAliveStrategy arg3, org.apache.http.conn.routing.HttpRoutePlanner arg4, org.apache.http.protocol.HttpProcessor arg5, org.apache.http.client.HttpRequestRetryHandler arg6, org.apache.http.client.RedirectStrategy arg7, org.apache.http.client.AuthenticationStrategy arg8, org.apache.http.client.AuthenticationStrategy arg9, org.apache.http.client.UserTokenHandler arg10, org.apache.http.params.HttpParams arg11) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.client.DefaultRequestDirector.<init>
        // Доступ к полям: org.apache.http.impl.client.AbstractHttpClient.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.params.HttpParams determineParams(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getParams, org.apache.http.HttpRequest.getParams, org.apache.http.impl.client.ClientParamsStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.AbstractHttpClient.getConnectionManager, org.apache.http.conn.ClientConnectionManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
