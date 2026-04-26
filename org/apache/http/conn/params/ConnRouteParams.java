package org.apache.http.conn.params;

// Декомпилировано с демаппингом из: org/apache/http/conn/params/ConnRouteParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ConnRouteParams implements org.apache.http.conn.params.ConnRoutePNames {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.HttpHost NO_HOST;
    public static final org.apache.http.conn.routing.HttpRoute NO_ROUTE;

    // ========== МЕТОДЫ ==========

    private ConnRouteParams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.HttpHost getDefaultProxy(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Parameters", "http.route.default-proxy"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter, org.apache.http.HttpHost.equals
        // Доступ к полям: org.apache.http.conn.params.ConnRouteParams.NO_HOST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setDefaultProxy(org.apache.http.params.HttpParams arg0, org.apache.http.HttpHost arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Parameters", "http.route.default-proxy"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.conn.routing.HttpRoute getForcedRoute(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Parameters", "http.route.forced-route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter, org.apache.http.conn.routing.HttpRoute.equals
        // Доступ к полям: org.apache.http.conn.params.ConnRouteParams.NO_ROUTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setForcedRoute(org.apache.http.params.HttpParams arg0, org.apache.http.conn.routing.HttpRoute arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Parameters", "http.route.forced-route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.net.InetAddress getLocalAddress(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Parameters", "http.route.local-address"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setLocalAddress(org.apache.http.params.HttpParams arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Parameters", "http.route.local-address"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
