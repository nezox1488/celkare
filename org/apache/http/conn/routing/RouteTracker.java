package org.apache.http.conn.routing;

// Декомпилировано с демаппингом из: org/apache/http/conn/routing/RouteTracker.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class RouteTracker implements org.apache.http.conn.routing.RouteInfo, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpHost targetHost;
    private final java.net.InetAddress localAddress;
    private boolean connected;
    private org.apache.http.HttpHost[] proxyChain;
    private org.apache.http.conn.routing.RouteInfo$TunnelType tunnelled;
    private org.apache.http.conn.routing.RouteInfo$LayerType layered;
    private boolean secure;

    // ========== МЕТОДЫ ==========

    public RouteTracker(org.apache.http.HttpHost arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Target host"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.targetHost, org.apache.http.conn.routing.RouteTracker.localAddress, org.apache.http.conn.routing.RouteInfo$TunnelType.PLAIN, org.apache.http.conn.routing.RouteTracker.tunnelled, org.apache.http.conn.routing.RouteInfo$LayerType.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 16
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteInfo$TunnelType.PLAIN, org.apache.http.conn.routing.RouteTracker.tunnelled, org.apache.http.conn.routing.RouteInfo$LayerType.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RouteTracker(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.conn.routing.HttpRoute.getLocalAddress, org.apache.http.conn.routing.RouteTracker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void connectTarget(boolean arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Already connected"
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void connectProxy(org.apache.http.HttpHost arg0, boolean arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Proxy host", "Already connected"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void tunnelTarget(boolean arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "No tunnel unless connected", "No tunnel without proxy"
        // Вызовы методов: org.apache.http.util.Asserts.check, org.apache.http.util.Asserts.notNull
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED, org.apache.http.conn.routing.RouteTracker.tunnelled, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void tunnelProxy(org.apache.http.HttpHost arg0, boolean arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "Proxy host", "No tunnel unless connected", "No tunnel without proxy"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check, org.apache.http.util.Asserts.notNull, java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void layerProtocol(boolean arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "No layered protocol unless con..."
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteInfo$LayerType.LAYERED, org.apache.http.conn.routing.RouteTracker.layered, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.HttpHost getTargetHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.targetHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getHopCount() {
        // Байткод инструкций: 21
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.proxyChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final org.apache.http.HttpHost getHopTarget(int arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "Hop index", "Hop index exceeds tracked rout..."
        // Вызовы методов: org.apache.http.util.Args.notNegative, org.apache.http.conn.routing.RouteTracker.getHopCount, org.apache.http.util.Args.check
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteTracker.targetHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.HttpHost getProxyHost() {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.proxyChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isConnected() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final org.apache.http.conn.routing.RouteInfo$TunnelType getTunnelType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.tunnelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isTunnelled() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.tunnelled, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final org.apache.http.conn.routing.RouteInfo$LayerType getLayerType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.layered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isLayered() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.layered, org.apache.http.conn.routing.RouteInfo$LayerType.LAYERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSecure() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final org.apache.http.conn.routing.HttpRoute toRoute() {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.<init>
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.targetHost, org.apache.http.conn.routing.RouteTracker.localAddress, org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: org.apache.http.util.LangUtils.equals и другие...
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.secure, org.apache.http.conn.routing.RouteTracker.tunnelled, org.apache.http.conn.routing.RouteTracker.layered, org.apache.http.conn.routing.RouteTracker.targetHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode и другие...
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.targetHost, org.apache.http.conn.routing.RouteTracker.localAddress, org.apache.http.conn.routing.RouteTracker.proxyChain, org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 111
        // Строковые константы: "RouteTracker[", "->", "}->" и еще 1
        // Вызовы методов: org.apache.http.conn.routing.RouteTracker.getHopCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.conn.routing.RouteTracker.localAddress, org.apache.http.conn.routing.RouteTracker.connected, org.apache.http.conn.routing.RouteTracker.tunnelled, org.apache.http.conn.routing.RouteInfo$TunnelType.TUNNELLED, org.apache.http.conn.routing.RouteTracker.layered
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
