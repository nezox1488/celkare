package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/AbstractPoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractPoolEntry {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.conn.ClientConnectionOperator connOperator;
    protected final org.apache.http.conn.OperatedClientConnection connection;
    protected volatile org.apache.http.conn.routing.HttpRoute route;
    protected volatile java.lang.Object state;
    protected volatile org.apache.http.conn.routing.RouteTracker tracker;

    // ========== МЕТОДЫ ==========

    protected AbstractPoolEntry(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.conn.routing.HttpRoute arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Connection operator"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.conn.ClientConnectionOperator.createConnection
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.connOperator, org.apache.http.impl.conn.AbstractPoolEntry.connection, org.apache.http.impl.conn.AbstractPoolEntry.route, org.apache.http.impl.conn.AbstractPoolEntry.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getState() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void open(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 77
        // Строковые константы: "Route", "HTTP parameters", "Connection already open" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.routing.RouteTracker.isConnected, org.apache.http.util.Asserts.check, org.apache.http.conn.routing.RouteTracker.<init>, org.apache.http.conn.routing.HttpRoute.getProxyHost и другие...
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.tracker, org.apache.http.impl.conn.AbstractPoolEntry.connOperator, org.apache.http.impl.conn.AbstractPoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tunnelTarget(boolean arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "HTTP parameters", "Route tracker", "Connection not open" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected, org.apache.http.util.Asserts.check, org.apache.http.conn.routing.RouteTracker.isTunnelled
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.tracker, org.apache.http.impl.conn.AbstractPoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tunnelProxy(org.apache.http.HttpHost arg0, boolean arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "Next proxy", "Parameters", "Route tracker" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected, org.apache.http.util.Asserts.check, org.apache.http.conn.OperatedClientConnection.update
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.tracker, org.apache.http.impl.conn.AbstractPoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void layerProtocol(org.apache.http.protocol.HttpContext arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "HTTP parameters", "Route tracker", "Connection not open" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected, org.apache.http.util.Asserts.check, org.apache.http.conn.routing.RouteTracker.isTunnelled
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.tracker, org.apache.http.impl.conn.AbstractPoolEntry.connOperator, org.apache.http.impl.conn.AbstractPoolEntry.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void shutdownEntry() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.tracker, org.apache.http.impl.conn.AbstractPoolEntry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
