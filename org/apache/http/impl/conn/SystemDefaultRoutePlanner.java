package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/SystemDefaultRoutePlanner.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SystemDefaultRoutePlanner extends org.apache.http.impl.conn.DefaultRoutePlanner {

    // ========== ПОЛЯ ==========
    private final java.net.ProxySelector proxySelector;

    // ========== МЕТОДЫ ==========

    public SystemDefaultRoutePlanner(org.apache.http.conn.SchemePortResolver arg0, java.net.ProxySelector arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.DefaultRoutePlanner.<init>, java.net.ProxySelector.getDefault
        // Доступ к полям: org.apache.http.impl.conn.SystemDefaultRoutePlanner.proxySelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SystemDefaultRoutePlanner(java.net.ProxySelector arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.SystemDefaultRoutePlanner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpHost determineProxy(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 74
        // Строковые константы: "Cannot convert host to URI: ", "Unable to handle non-Inet prox..."
        // Вызовы методов: org.apache.http.HttpHost.toURI, java.net.URI.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.SystemDefaultRoutePlanner.proxySelector, java.net.Proxy$Type.HTTP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getHost(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.net.InetSocketAddress.isUnresolved, java.net.InetSocketAddress.getHostName, java.net.InetSocketAddress.getAddress, java.net.InetAddress.getHostAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.Proxy chooseProxy(java.util.List arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.List.size, java.util.List.get, java.net.Proxy.type, java.net.Proxy$Type.ordinal
        // Доступ к полям: org.apache.http.impl.conn.SystemDefaultRoutePlanner$1.$SwitchMap$java$net$Proxy$Type, java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
