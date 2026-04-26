package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/HttpPoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class HttpPoolEntry extends org.apache.http.pool.PoolEntry {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.conn.routing.RouteTracker tracker;

    // ========== МЕТОДЫ ==========

    public HttpPoolEntry(org.apache.commons.logging.Log arg0, java.lang.String arg1, org.apache.http.conn.routing.HttpRoute arg2, org.apache.http.conn.OperatedClientConnection arg3, long arg4, java.util.concurrent.TimeUnit arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.pool.PoolEntry.<init>, org.apache.http.conn.routing.RouteTracker.<init>
        // Доступ к полям: org.apache.http.impl.conn.HttpPoolEntry.log, org.apache.http.impl.conn.HttpPoolEntry.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExpired(long arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Connection ", " expired @ "
        // Вызовы методов: org.apache.http.pool.PoolEntry.isExpired, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.HttpPoolEntry.getExpiry
        // Доступ к полям: org.apache.http.impl.conn.HttpPoolEntry.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    org.apache.http.conn.routing.RouteTracker getTracker() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.HttpPoolEntry.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.conn.routing.HttpRoute getPlannedRoute() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.conn.routing.HttpRoute getEffectiveRoute() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.routing.RouteTracker.toRoute
        // Доступ к полям: org.apache.http.impl.conn.HttpPoolEntry.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isClosed() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getConnection, org.apache.http.conn.OperatedClientConnection.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 18
        // Строковые константы: "I/O error closing connection"
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getConnection, org.apache.http.conn.OperatedClientConnection.close, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.HttpPoolEntry.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
