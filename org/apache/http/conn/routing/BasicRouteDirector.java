package org.apache.http.conn.routing;

// Декомпилировано с демаппингом из: org/apache/http/conn/routing/BasicRouteDirector.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicRouteDirector implements org.apache.http.conn.routing.HttpRouteDirector {

    // ========== МЕТОДЫ ==========

    public BasicRouteDirector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextStep(org.apache.http.conn.routing.RouteInfo arg0, org.apache.http.conn.routing.RouteInfo arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Planned route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.routing.RouteInfo.getHopCount, org.apache.http.conn.routing.BasicRouteDirector.firstStep, org.apache.http.conn.routing.BasicRouteDirector.proxiedStep, org.apache.http.conn.routing.BasicRouteDirector.directStep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int firstStep(org.apache.http.conn.routing.RouteInfo arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.conn.routing.RouteInfo.getHopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int directStep(org.apache.http.conn.routing.RouteInfo arg0, org.apache.http.conn.routing.RouteInfo arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.http.conn.routing.RouteInfo.getHopCount, org.apache.http.conn.routing.RouteInfo.getTargetHost, org.apache.http.HttpHost.equals, org.apache.http.conn.routing.RouteInfo.isSecure, org.apache.http.conn.routing.RouteInfo.getLocalAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int proxiedStep(org.apache.http.conn.routing.RouteInfo arg0, org.apache.http.conn.routing.RouteInfo arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: org.apache.http.conn.routing.RouteInfo.getHopCount, org.apache.http.conn.routing.RouteInfo.getTargetHost, org.apache.http.HttpHost.equals, org.apache.http.conn.routing.RouteInfo.getHopTarget, org.apache.http.conn.routing.RouteInfo.isTunnelled и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
