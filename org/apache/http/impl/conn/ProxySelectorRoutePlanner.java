package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/ProxySelectorRoutePlanner.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ProxySelectorRoutePlanner implements org.apache.http.conn.routing.HttpRoutePlanner {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;
    protected java.net.ProxySelector proxySelector;

    // ========== МЕТОДЫ ==========

    public ProxySelectorRoutePlanner(org.apache.http.conn.scheme.SchemeRegistry arg0, java.net.ProxySelector arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "SchemeRegistry"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.ProxySelectorRoutePlanner.schemeRegistry, org.apache.http.impl.conn.ProxySelectorRoutePlanner.proxySelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.ProxySelector getProxySelector() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.ProxySelectorRoutePlanner.proxySelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setProxySelector(java.net.ProxySelector arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.ProxySelectorRoutePlanner.proxySelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.routing.HttpRoute determineRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 57
        // Строковые константы: "HTTP request", "Target host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.getParams, org.apache.http.conn.params.ConnRouteParams.getForcedRoute, org.apache.http.util.Asserts.notNull, org.apache.http.conn.params.ConnRouteParams.getLocalAddress и другие...
        // Доступ к полям: org.apache.http.impl.conn.ProxySelectorRoutePlanner.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpHost determineProxy(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 91
        // Строковые константы: "Cannot convert host to URI: ", "Unable to handle non-Inet prox..."
        // Вызовы методов: java.net.ProxySelector.getDefault, org.apache.http.HttpHost.toURI, java.net.URI.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.ProxySelectorRoutePlanner.proxySelector, java.net.Proxy$Type.HTTP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getHost(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.net.InetSocketAddress.isUnresolved, java.net.InetSocketAddress.getHostName, java.net.InetSocketAddress.getAddress, java.net.InetAddress.getHostAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.Proxy chooseProxy(java.util.List arg0, org.apache.http.HttpHost arg1, org.apache.http.HttpRequest arg2, org.apache.http.protocol.HttpContext arg3) {
        // Байткод инструкций: 41
        // Строковые константы: "List of proxies"
        // Вызовы методов: org.apache.http.util.Args.notEmpty, java.util.List.size, java.util.List.get, java.net.Proxy.type, java.net.Proxy$Type.ordinal
        // Доступ к полям: org.apache.http.impl.conn.ProxySelectorRoutePlanner$1.$SwitchMap$java$net$Proxy$Type, java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
