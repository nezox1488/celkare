package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/MainClientExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class MainClientExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.protocol.HttpRequestExecutor requestExecutor;
    private final org.apache.http.conn.HttpClientConnectionManager connManager;
    private final org.apache.http.ConnectionReuseStrategy reuseStrategy;
    private final org.apache.http.conn.ConnectionKeepAliveStrategy keepAliveStrategy;
    private final org.apache.http.protocol.HttpProcessor proxyHttpProcessor;
    private final org.apache.http.client.AuthenticationStrategy targetAuthStrategy;
    private final org.apache.http.client.AuthenticationStrategy proxyAuthStrategy;
    private final org.apache.http.impl.auth.HttpAuthenticator authenticator;
    private final org.apache.http.client.UserTokenHandler userTokenHandler;
    private final org.apache.http.conn.routing.HttpRouteDirector routeDirector;

    // ========== МЕТОДЫ ==========

    public MainClientExec(org.apache.http.protocol.HttpRequestExecutor arg0, org.apache.http.conn.HttpClientConnectionManager arg1, org.apache.http.ConnectionReuseStrategy arg2, org.apache.http.conn.ConnectionKeepAliveStrategy arg3, org.apache.http.client.AuthenticationStrategy arg4, org.apache.http.client.AuthenticationStrategy arg5, org.apache.http.client.UserTokenHandler arg6) {
        // Байткод инструкций: 86
        // Строковые константы: "HTTP request executor", "Client connection manager", "Connection reuse strategy" и еще 4
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.impl.auth.HttpAuthenticator.<init> и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MainClientExec.log, org.apache.http.impl.execchain.MainClientExec.authenticator, org.apache.http.impl.execchain.MainClientExec.proxyHttpProcessor, org.apache.http.impl.execchain.MainClientExec.routeDirector, org.apache.http.impl.execchain.MainClientExec.requestExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 542
        // Строковые константы: "HTTP route", "HTTP request", "HTTP context" и еще 29
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.getTargetAuthState, org.apache.http.auth.AuthState.<init>, org.apache.http.client.protocol.HttpClientContext.setAttribute, org.apache.http.client.protocol.HttpClientContext.getProxyAuthState и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MainClientExec.connManager, java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.http.impl.execchain.MainClientExec.log, org.apache.http.impl.execchain.MainClientExec.authenticator, org.apache.http.impl.execchain.MainClientExec.requestExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void establishRoute(org.apache.http.auth.AuthState arg0, org.apache.http.HttpClientConnection arg1, org.apache.http.conn.routing.HttpRoute arg2, org.apache.http.HttpRequest arg3, org.apache.http.client.protocol.HttpClientContext arg4) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 160
        // Строковые константы: "Tunnel to target created.", "Tunnel to proxy created.", "Unable to establish route: pla..." и еще 3
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getRequestConfig, org.apache.http.client.config.RequestConfig.getConnectTimeout, org.apache.http.conn.routing.RouteTracker.<init>, org.apache.http.conn.routing.RouteTracker.toRoute, org.apache.http.conn.routing.HttpRouteDirector.nextStep и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MainClientExec.routeDirector, org.apache.http.impl.execchain.MainClientExec.connManager, org.apache.http.impl.execchain.MainClientExec.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean createTunnelToTarget(org.apache.http.auth.AuthState arg0, org.apache.http.HttpClientConnection arg1, org.apache.http.conn.routing.HttpRoute arg2, org.apache.http.HttpRequest arg3, org.apache.http.client.protocol.HttpClientContext arg4) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 168
        // Строковые константы: "CONNECT", "Proxy-Authorization", "Unexpected response to CONNECT..." и еще 2
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getRequestConfig, org.apache.http.client.config.RequestConfig.getConnectTimeout, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.HttpHost.toHostString и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MainClientExec.requestExecutor, org.apache.http.impl.execchain.MainClientExec.proxyHttpProcessor, org.apache.http.impl.execchain.MainClientExec.connManager, org.apache.http.impl.execchain.MainClientExec.authenticator, org.apache.http.impl.execchain.MainClientExec.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean createTunnelToProxy(org.apache.http.conn.routing.HttpRoute arg0, int arg1, org.apache.http.client.protocol.HttpClientContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 5
        // Строковые константы: "Proxy chains are not supported..."
        // Вызовы методов: org.apache.http.HttpException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean needAuthentication(org.apache.http.auth.AuthState arg0, org.apache.http.auth.AuthState arg1, org.apache.http.conn.routing.HttpRoute arg2, org.apache.http.HttpResponse arg3, org.apache.http.client.protocol.HttpClientContext arg4) {
        // Байткод инструкций: 87
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getRequestConfig, org.apache.http.client.config.RequestConfig.isAuthenticationEnabled, org.apache.http.client.protocol.HttpClientContext.getTargetHost, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.HttpHost.getPort и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MainClientExec.authenticator, org.apache.http.impl.execchain.MainClientExec.targetAuthStrategy, org.apache.http.impl.execchain.MainClientExec.proxyAuthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
