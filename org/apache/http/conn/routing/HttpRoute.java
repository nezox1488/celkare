package org.apache.http.conn.routing;

// Декомпилировано с демаппингом из: org/apache/http/conn/routing/HttpRoute.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class HttpRoute implements org.apache.http.conn.routing.RouteInfo, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpHost targetHost;
    private final java.net.InetAddress localAddress;
    private final java.util.List proxyChain;
    private final org.apache.http.conn.routing.RouteInfo$TunnelType tunnelled;
    private final org.apache.http.conn.routing.RouteInfo$LayerType layered;
    private final boolean secure;

    // ========== МЕТОДЫ ==========

    private HttpRoute(org.apache.http.HttpHost arg0, java.net.InetAddress arg1, java.util.List arg2, boolean arg3, org.apache.http.conn.routing.RouteInfo$TunnelType arg4, org.apache.http.conn.routing.RouteInfo$LayerType arg5) {
        // Байткод инструкций: 65
        // Строковые константы: "Target host", "Proxy required if tunnelled"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.util.List.isEmpty, java.util.ArrayList.<init>, org.apache.http.util.Args.check и другие...
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.targetHost, org.apache.http.conn.routing.HttpRoute.localAddress, org.apache.http.conn.routing.HttpRoute.proxyChain, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED, org.apache.http.conn.routing.HttpRoute.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRoute(org.apache.http.HttpHost arg0, java.net.InetAddress arg1, org.apache.http.HttpHost[] arg2, boolean arg3, org.apache.http.conn.routing.RouteInfo$TunnelType arg4, org.apache.http.conn.routing.RouteInfo$LayerType arg5) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.asList, org.apache.http.conn.routing.HttpRoute.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRoute(org.apache.http.HttpHost arg0, java.net.InetAddress arg1, org.apache.http.HttpHost arg2, boolean arg3, org.apache.http.conn.routing.RouteInfo$TunnelType arg4, org.apache.http.conn.routing.RouteInfo$LayerType arg5) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Collections.singletonList, org.apache.http.conn.routing.HttpRoute.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRoute(org.apache.http.HttpHost arg0, java.net.InetAddress arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collections.emptyList, org.apache.http.conn.routing.HttpRoute.<init>
        // Доступ к полям: org.apache.http.conn.routing.RouteInfo$TunnelType.PLAIN, org.apache.http.conn.routing.RouteInfo$LayerType.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRoute(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collections.emptyList, org.apache.http.conn.routing.HttpRoute.<init>
        // Доступ к полям: org.apache.http.conn.routing.RouteInfo$TunnelType.PLAIN, org.apache.http.conn.routing.RouteInfo$LayerType.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRoute(org.apache.http.HttpHost arg0, java.net.InetAddress arg1, org.apache.http.HttpHost arg2, boolean arg3) {
        // Байткод инструкций: 24
        // Строковые константы: "Proxy host"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Collections.singletonList, org.apache.http.conn.routing.HttpRoute.<init>
        // Доступ к полям: org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED, org.apache.http.conn.routing.RouteInfo$TunnelType.PLAIN, org.apache.http.conn.routing.RouteInfo$LayerType.LAYERED, org.apache.http.conn.routing.RouteInfo$LayerType.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpHost arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.HttpHost getTargetHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.targetHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.InetSocketAddress getLocalSocketAddress() {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.InetSocketAddress.<init>
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getHopCount() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.proxyChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final org.apache.http.HttpHost getHopTarget(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Hop index", "Hop index exceeds tracked rout..."
        // Вызовы методов: org.apache.http.util.Args.notNegative, org.apache.http.conn.routing.HttpRoute.getHopCount, org.apache.http.util.Args.check, java.util.List.get
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.proxyChain, org.apache.http.conn.routing.HttpRoute.targetHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.HttpHost getProxyHost() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.isEmpty, java.util.List.get
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.proxyChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.routing.RouteInfo$TunnelType getTunnelType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.tunnelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isTunnelled() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.tunnelled, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final org.apache.http.conn.routing.RouteInfo$LayerType getLayerType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.layered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isLayered() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.layered, org.apache.http.conn.routing.RouteInfo$LayerType.LAYERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSecure() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.http.util.LangUtils.equals и другие...
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.secure, org.apache.http.conn.routing.HttpRoute.tunnelled, org.apache.http.conn.routing.HttpRoute.layered, org.apache.http.conn.routing.HttpRoute.targetHost, org.apache.http.conn.routing.HttpRoute.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.targetHost, org.apache.http.conn.routing.HttpRoute.localAddress, org.apache.http.conn.routing.HttpRoute.proxyChain, org.apache.http.conn.routing.HttpRoute.secure, org.apache.http.conn.routing.HttpRoute.tunnelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 90
        // Строковые константы: "->", "}->", "->"
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.getHopCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.http.conn.routing.HttpRoute.localAddress, org.apache.http.conn.routing.HttpRoute.tunnelled, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED, org.apache.http.conn.routing.HttpRoute.layered, org.apache.http.conn.routing.RouteInfo$LayerType.LAYERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
