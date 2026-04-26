package org.apache.http.conn.params;

// Декомпилировано с демаппингом из: org/apache/http/conn/params/ConnPerRouteBean.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ConnPerRouteBean implements org.apache.http.conn.params.ConnPerRoute {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_MAX_CONNECTIONS_PER_ROUTE = 2;
    private final java.util.concurrent.ConcurrentHashMap maxPerHostMap;
    private volatile int defaultMax;

    // ========== МЕТОДЫ ==========

    public ConnPerRouteBean(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, org.apache.http.conn.params.ConnPerRouteBean.setDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.maxPerHostMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConnPerRouteBean() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.params.ConnPerRouteBean.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultMax() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.defaultMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDefaultMaxPerRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.defaultMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDefaultMaxPerRoute(int arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Defautl max per route"
        // Вызовы методов: org.apache.http.util.Args.positive
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.defaultMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxForRoute(org.apache.http.conn.routing.HttpRoute arg0, int arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP route", "Max per route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Args.positive, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentHashMap.put
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.maxPerHostMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxForRoute(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "HTTP route"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.ConcurrentHashMap.get, java.lang.Integer.intValue
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.maxPerHostMap, org.apache.http.conn.params.ConnPerRouteBean.defaultMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxForRoutes(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.clear, java.util.concurrent.ConcurrentHashMap.putAll
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.maxPerHostMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.toString
        // Доступ к полям: org.apache.http.conn.params.ConnPerRouteBean.maxPerHostMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
