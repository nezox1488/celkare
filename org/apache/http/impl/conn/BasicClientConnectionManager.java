package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/BasicClientConnectionManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicClientConnectionManager implements org.apache.http.conn.ClientConnectionManager {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private static final java.util.concurrent.atomic.AtomicLong COUNTER;
    public static final java.lang.String MISUSE_MESSAGE = "Invalid use of BasicClientConnManager: connection still allocated.
Make sure to release the connection before allocating another one.";
    private final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;
    private final org.apache.http.conn.ClientConnectionOperator connOperator;
    private org.apache.http.impl.conn.HttpPoolEntry poolEntry;
    private org.apache.http.impl.conn.ManagedClientConnectionImpl conn;
    private volatile boolean shutdown;

    // ========== МЕТОДЫ ==========

    public BasicClientConnectionManager(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Scheme registry"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.BasicClientConnectionManager.createConnectionOperator
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.log, org.apache.http.impl.conn.BasicClientConnectionManager.schemeRegistry, org.apache.http.impl.conn.BasicClientConnectionManager.connOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicClientConnectionManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.SchemeRegistryFactory.createDefault, org.apache.http.impl.conn.BasicClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.BasicClientConnectionManager.shutdown, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.ClientConnectionOperator createConnectionOperator(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.DefaultClientConnectionOperator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.ClientConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.BasicClientConnectionManager$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void assertNotShutdown() {
        // Байткод инструкций: 11
        // Строковые константы: "Connection manager has been sh..."
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.http.conn.ManagedClientConnection getConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 115
        // Строковые константы: "Route", "Get connection for route ", "Invalid use of BasicClientConn..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.BasicClientConnectionManager.assertNotShutdown, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.log, org.apache.http.impl.conn.BasicClientConnectionManager.conn, org.apache.http.impl.conn.BasicClientConnectionManager.poolEntry, org.apache.http.impl.conn.BasicClientConnectionManager.COUNTER, org.apache.http.impl.conn.BasicClientConnectionManager.connOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownConnection(org.apache.http.HttpClientConnection arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "I/O exception shutting down co..."
        // Вызовы методов: org.apache.http.HttpClientConnection.shutdown, org.apache.commons.logging.Log.isDebugEnabled, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection(org.apache.http.conn.ManagedClientConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 189
        // Строковые константы: "Connection class mismatch, con...", "Releasing connection ", "Connection not obtained from t..." и еще 4
        // Вызовы методов: org.apache.http.util.Args.check, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.log, org.apache.http.impl.conn.BasicClientConnectionManager.shutdown, org.apache.http.impl.conn.BasicClientConnectionManager.poolEntry, java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.http.impl.conn.BasicClientConnectionManager.conn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.http.impl.conn.BasicClientConnectionManager.assertNotShutdown, java.lang.System.currentTimeMillis, org.apache.http.impl.conn.HttpPoolEntry.isExpired, org.apache.http.impl.conn.HttpPoolEntry.close, org.apache.http.impl.conn.HttpPoolEntry.getTracker
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Time unit"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.BasicClientConnectionManager.assertNotShutdown, java.util.concurrent.TimeUnit.toMillis, java.lang.System.currentTimeMillis, org.apache.http.impl.conn.HttpPoolEntry.getUpdated и другие...
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.close
        // Доступ к полям: org.apache.http.impl.conn.BasicClientConnectionManager.shutdown, org.apache.http.impl.conn.BasicClientConnectionManager.poolEntry, org.apache.http.impl.conn.BasicClientConnectionManager.conn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
