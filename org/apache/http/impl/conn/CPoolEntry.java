package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/CPoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class CPoolEntry extends org.apache.http.pool.PoolEntry {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private volatile boolean routeComplete;

    // ========== МЕТОДЫ ==========

    public CPoolEntry(org.apache.commons.logging.Log arg0, java.lang.String arg1, org.apache.http.conn.routing.HttpRoute arg2, org.apache.http.conn.ManagedHttpClientConnection arg3, long arg4, java.util.concurrent.TimeUnit arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.pool.PoolEntry.<init>
        // Доступ к полям: org.apache.http.impl.conn.CPoolEntry.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void markRouteComplete() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.CPoolEntry.routeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRouteComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.CPoolEntry.routeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void closeConnection() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.HttpClientConnection.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdownConnection() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.HttpClientConnection.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExpired(long arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Connection ", " expired @ "
        // Вызовы методов: org.apache.http.pool.PoolEntry.isExpired, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.CPoolEntry.getExpiry
        // Доступ к полям: org.apache.http.impl.conn.CPoolEntry.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isClosed() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.HttpClientConnection.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 14
        // Строковые константы: "I/O error closing connection"
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.closeConnection, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.CPoolEntry.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
