package org.apache.http.conn.routing;

// Декомпилировано с демаппингом из: org/apache/http/conn/routing/HttpRouteDirector.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRouteDirector {

    // ========== ПОЛЯ ==========
    public static final int UNREACHABLE = -1;
    public static final int COMPLETE = 0;
    public static final int CONNECT_TARGET = 1;
    public static final int CONNECT_PROXY = 2;
    public static final int TUNNEL_TARGET = 3;
    public static final int TUNNEL_PROXY = 4;
    public static final int LAYER_PROTOCOL = 5;

    // ========== МЕТОДЫ ==========

    public abstract int nextStep(org.apache.http.conn.routing.RouteInfo arg0, org.apache.http.conn.routing.RouteInfo arg1);

}
