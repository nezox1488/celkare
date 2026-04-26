package org.apache.http.conn.routing;

// Декомпилировано с демаппингом из: org/apache/http/conn/routing/RouteInfo.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface RouteInfo {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpHost getTargetHost();

    public abstract java.net.InetAddress getLocalAddress();

    public abstract int getHopCount();

    public abstract org.apache.http.HttpHost getHopTarget(int arg0);

    public abstract org.apache.http.HttpHost getProxyHost();

    public abstract org.apache.http.conn.routing.RouteInfo$TunnelType getTunnelType();

    public abstract boolean isTunnelled();

    public abstract org.apache.http.conn.routing.RouteInfo$LayerType getLayerType();

    public abstract boolean isLayered();

    public abstract boolean isSecure();

}
