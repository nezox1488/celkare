package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultRequestDirector.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultRequestDirector implements org.apache.http.client.RequestDirector {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    protected final org.apache.http.conn.ClientConnectionManager connManager;
    protected final org.apache.http.conn.routing.HttpRoutePlanner routePlanner;
    protected final org.apache.http.ConnectionReuseStrategy reuseStrategy;
    protected final org.apache.http.conn.ConnectionKeepAliveStrategy keepAliveStrategy;
    protected final org.apache.http.protocol.HttpRequestExecutor requestExec;
    protected final org.apache.http.protocol.HttpProcessor httpProcessor;
    protected final org.apache.http.client.HttpRequestRetryHandler retryHandler;
    protected final org.apache.http.client.RedirectHandler redirectHandler;
    protected final org.apache.http.client.RedirectStrategy redirectStrategy;
    protected final org.apache.http.client.AuthenticationHandler targetAuthHandler;
    protected final org.apache.http.client.AuthenticationStrategy targetAuthStrategy;
    protected final org.apache.http.client.AuthenticationHandler proxyAuthHandler;
    protected final org.apache.http.client.AuthenticationStrategy proxyAuthStrategy;
    protected final org.apache.http.client.UserTokenHandler userTokenHandler;
    protected final org.apache.http.params.HttpParams params;
    protected org.apache.http.conn.ManagedClientConnection managedConn;
    protected final org.apache.http.auth.AuthState targetAuthState;
    protected final org.apache.http.auth.AuthState proxyAuthState;
    private final org.apache.http.impl.client.HttpAuthenticator authenticator;
    private int execCount;
    private int redirectCount;
    private final int maxRedirects;
    private org.apache.http.HttpHost virtualHost;

    // ========== МЕТОДЫ ==========

    public DefaultRequestDirector(org.apache.http.protocol.HttpRequestExecutor arg0, org.apache.http.conn.ClientConnectionManager arg1, org.apache.http.ConnectionReuseStrategy arg2, org.apache.http.conn.ConnectionKeepAliveStrategy arg3, org.apache.http.conn.routing.HttpRoutePlanner arg4, org.apache.http.protocol.HttpProcessor arg5, org.apache.http.client.HttpRequestRetryHandler arg6, org.apache.http.client.RedirectHandler arg7, org.apache.http.client.AuthenticationHandler arg8, org.apache.http.client.AuthenticationHandler arg9, org.apache.http.client.UserTokenHandler arg10, org.apache.http.params.HttpParams arg11) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.<init>, org.apache.http.impl.client.AuthenticationStrategyAdaptor.<init>, org.apache.http.impl.client.DefaultRequestDirector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultRequestDirector(org.apache.commons.logging.Log arg0, org.apache.http.protocol.HttpRequestExecutor arg1, org.apache.http.conn.ClientConnectionManager arg2, org.apache.http.ConnectionReuseStrategy arg3, org.apache.http.conn.ConnectionKeepAliveStrategy arg4, org.apache.http.conn.routing.HttpRoutePlanner arg5, org.apache.http.protocol.HttpProcessor arg6, org.apache.http.client.HttpRequestRetryHandler arg7, org.apache.http.client.RedirectStrategy arg8, org.apache.http.client.AuthenticationHandler arg9, org.apache.http.client.AuthenticationHandler arg10, org.apache.http.client.UserTokenHandler arg11, org.apache.http.params.HttpParams arg12) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.client.AuthenticationStrategyAdaptor.<init>, org.apache.http.impl.client.DefaultRequestDirector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultRequestDirector(org.apache.commons.logging.Log arg0, org.apache.http.protocol.HttpRequestExecutor arg1, org.apache.http.conn.ClientConnectionManager arg2, org.apache.http.ConnectionReuseStrategy arg3, org.apache.http.conn.ConnectionKeepAliveStrategy arg4, org.apache.http.conn.routing.HttpRoutePlanner arg5, org.apache.http.protocol.HttpProcessor arg6, org.apache.http.client.HttpRequestRetryHandler arg7, org.apache.http.client.RedirectStrategy arg8, org.apache.http.client.AuthenticationStrategy arg9, org.apache.http.client.AuthenticationStrategy arg10, org.apache.http.client.UserTokenHandler arg11, org.apache.http.params.HttpParams arg12) {
        // Байткод инструкций: 168
        // Строковые константы: "Log", "Request executor", "Client connection manager" и еще 11
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.impl.client.HttpAuthenticator.<init>, org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.getHandler, org.apache.http.impl.client.AuthenticationStrategyAdaptor.getHandler и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.log, org.apache.http.impl.client.DefaultRequestDirector.authenticator, org.apache.http.impl.client.DefaultRequestDirector.requestExec, org.apache.http.impl.client.DefaultRequestDirector.connManager, org.apache.http.impl.client.DefaultRequestDirector.reuseStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.impl.client.RequestWrapper wrapRequest(org.apache.http.HttpRequest arg0) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.impl.client.EntityEnclosingRequestWrapper.<init>, org.apache.http.impl.client.RequestWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void rewriteRequestURI(org.apache.http.impl.client.RequestWrapper arg0, org.apache.http.conn.routing.HttpRoute arg1) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 66
        // Строковые константы: "Invalid URI: "
        // Вызовы методов: org.apache.http.impl.client.RequestWrapper.getURI, org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.conn.routing.HttpRoute.isTunnelled, java.net.URI.isAbsolute, org.apache.http.conn.routing.HttpRoute.getTargetHost и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 517
        // Строковые константы: "http.auth.target-scope", "http.auth.proxy-scope", "http.virtual-host" и еще 14
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.impl.client.DefaultRequestDirector.wrapRequest, org.apache.http.impl.client.RequestWrapper.setParams, org.apache.http.impl.client.DefaultRequestDirector.determineRoute, org.apache.http.impl.client.RequestWrapper.getParams и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.targetAuthState, org.apache.http.impl.client.DefaultRequestDirector.proxyAuthState, org.apache.http.impl.client.DefaultRequestDirector.params, org.apache.http.impl.client.DefaultRequestDirector.virtualHost, org.apache.http.impl.client.DefaultRequestDirector.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void tryConnect(org.apache.http.impl.client.RoutedRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 115
        // Строковые константы: "http.request", "I/O exception (", ") caught when connecting to " и еще 2
        // Вызовы методов: org.apache.http.impl.client.RoutedRequest.getRoute, org.apache.http.impl.client.RoutedRequest.getRequest, org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.conn.ManagedClientConnection.isOpen, org.apache.http.conn.ManagedClientConnection.open и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.managedConn, org.apache.http.impl.client.DefaultRequestDirector.params, org.apache.http.impl.client.DefaultRequestDirector.retryHandler, org.apache.http.impl.client.DefaultRequestDirector.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.HttpResponse tryExecute(org.apache.http.impl.client.RoutedRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 209
        // Строковые константы: "Cannot retry non-repeatable re...", "Cannot retry request with a no...", "Cannot retry request with a no..." и еще 10
        // Вызовы методов: org.apache.http.impl.client.RoutedRequest.getRequest, org.apache.http.impl.client.RoutedRequest.getRoute, org.apache.http.impl.client.RequestWrapper.incrementExecCount, org.apache.http.impl.client.RequestWrapper.isRepeatable, org.apache.commons.logging.Log.debug и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.execCount, org.apache.http.impl.client.DefaultRequestDirector.log, org.apache.http.impl.client.DefaultRequestDirector.managedConn, org.apache.http.impl.client.DefaultRequestDirector.params, org.apache.http.impl.client.DefaultRequestDirector.requestExec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void releaseConnection() {
        // Байткод инструкций: 18
        // Строковые константы: "IOException releasing connecti..."
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.releaseConnection, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.managedConn, org.apache.http.impl.client.DefaultRequestDirector.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.conn.routing.HttpRoute determineRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 17
        // Строковые константы: "http.default-host"
        // Вызовы методов: org.apache.http.HttpRequest.getParams, org.apache.http.params.HttpParams.getParameter, org.apache.http.conn.routing.HttpRoutePlanner.determineRoute
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.routePlanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void establishRoute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 114
        // Строковые константы: "Tunnel to target created.", "Tunnel to proxy created.", "Unable to establish route: pla..." и еще 3
        // Вызовы методов: org.apache.http.conn.routing.BasicRouteDirector.<init>, org.apache.http.conn.ManagedClientConnection.getRoute, org.apache.http.conn.routing.HttpRouteDirector.nextStep, org.apache.http.conn.ManagedClientConnection.open, org.apache.http.impl.client.DefaultRequestDirector.createTunnelToTarget и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.managedConn, org.apache.http.impl.client.DefaultRequestDirector.params, org.apache.http.impl.client.DefaultRequestDirector.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean createTunnelToTarget(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 185
        // Строковые константы: "http.target_host", "http.proxy_host", "http.connection" и еще 4
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.conn.ManagedClientConnection.isOpen, org.apache.http.conn.ManagedClientConnection.open, org.apache.http.impl.client.DefaultRequestDirector.createConnectRequest и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.managedConn, org.apache.http.impl.client.DefaultRequestDirector.params, org.apache.http.impl.client.DefaultRequestDirector.requestExec, org.apache.http.impl.client.DefaultRequestDirector.httpProcessor, org.apache.http.impl.client.DefaultRequestDirector.authenticator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean createTunnelToProxy(org.apache.http.conn.routing.HttpRoute arg0, int arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "Proxy chains are not supported..."
        // Вызовы методов: org.apache.http.HttpException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected org.apache.http.HttpRequest createConnectRequest(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "CONNECT"
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.HttpHost.getHostName, org.apache.http.HttpHost.getPort, org.apache.http.conn.ClientConnectionManager.getSchemeRegistry, org.apache.http.HttpHost.getSchemeName и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.connManager, org.apache.http.impl.client.DefaultRequestDirector.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.client.RoutedRequest handleResponse(org.apache.http.impl.client.RoutedRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 254
        // Строковые константы: "http.target_host", "Maximum redirects (", ") exceeded" и еще 5
        // Вызовы методов: org.apache.http.impl.client.RoutedRequest.getRoute, org.apache.http.impl.client.RoutedRequest.getRequest, org.apache.http.impl.client.RequestWrapper.getParams, org.apache.http.client.params.HttpClientParams.isAuthenticating, org.apache.http.protocol.HttpContext.getAttribute и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.connManager, org.apache.http.impl.client.DefaultRequestDirector.authenticator, org.apache.http.impl.client.DefaultRequestDirector.targetAuthStrategy, org.apache.http.impl.client.DefaultRequestDirector.targetAuthState, org.apache.http.impl.client.DefaultRequestDirector.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void abortConnection() {
        // Байткод инструкций: 39
        // Строковые константы: "Error releasing connection"
        // Вызовы методов: org.apache.http.conn.ManagedClientConnection.abortConnection, org.apache.commons.logging.Log.isDebugEnabled, java.io.IOException.getMessage, org.apache.commons.logging.Log.debug, org.apache.http.conn.ManagedClientConnection.releaseConnection
        // Доступ к полям: org.apache.http.impl.client.DefaultRequestDirector.managedConn, org.apache.http.impl.client.DefaultRequestDirector.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
