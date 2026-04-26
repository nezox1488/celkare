package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/SingleClientConnManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SingleClientConnManager implements org.apache.http.conn.ClientConnectionManager {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    public static final java.lang.String MISUSE_MESSAGE = "Invalid use of SingleClientConnManager: connection still allocated.
Make sure to release the connection before allocating another one.";
    protected final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;
    protected final org.apache.http.conn.ClientConnectionOperator connOperator;
    protected final boolean alwaysShutDown;
    protected volatile org.apache.http.impl.conn.SingleClientConnManager$PoolEntry uniquePoolEntry;
    protected volatile org.apache.http.impl.conn.SingleClientConnManager$ConnAdapter managedConn;
    protected volatile long lastReleaseTime;
    protected volatile long connectionExpiresTime;
    protected volatile boolean isShutDown;

    // ========== МЕТОДЫ ==========

    public SingleClientConnManager(org.apache.http.params.HttpParams arg0, org.apache.http.conn.scheme.SchemeRegistry arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SingleClientConnManager(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Scheme registry"
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.SingleClientConnManager.createConnectionOperator
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.log, org.apache.http.impl.conn.SingleClientConnManager.schemeRegistry, org.apache.http.impl.conn.SingleClientConnManager.connOperator, org.apache.http.impl.conn.SingleClientConnManager.uniquePoolEntry, org.apache.http.impl.conn.SingleClientConnManager.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SingleClientConnManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.SchemeRegistryFactory.createDefault, org.apache.http.impl.conn.SingleClientConnManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager.shutdown, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.schemeRegistry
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

    protected final void assertStillUp() throws java.lang.IllegalStateException {
        // Байткод инструкций: 11
        // Строковые константы: "Manager is shut down"
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.isShutDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.conn.ClientConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ManagedClientConnection getConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 120
        // Строковые константы: "Route", "Get connection for route ", "Invalid use of SingleClientCon..." и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.SingleClientConnManager.assertStillUp, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.log, org.apache.http.impl.conn.SingleClientConnManager.managedConn, org.apache.http.impl.conn.SingleClientConnManager.uniquePoolEntry, org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.connection, org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseConnection(org.apache.http.conn.ManagedClientConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 236
        // Строковые константы: "Connection class mismatch, con...", "Releasing connection ", "Connection not obtained from t..." и еще 2
        // Числовые константы: 9223372036854775807, 9223372036854775807, 9223372036854775807
        // Вызовы методов: org.apache.http.util.Args.check, org.apache.http.impl.conn.SingleClientConnManager.assertStillUp, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.log, org.apache.http.impl.conn.SingleClientConnManager$ConnAdapter.poolEntry, org.apache.http.impl.conn.SingleClientConnManager.alwaysShutDown, org.apache.http.impl.conn.SingleClientConnManager.managedConn, org.apache.http.impl.conn.SingleClientConnManager.lastReleaseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.http.impl.conn.SingleClientConnManager.closeIdleConnections
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.connectionExpiresTime, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Time unit", "Problem closing idle connectio..."
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager.assertStillUp, org.apache.http.util.Args.notNull, org.apache.http.conn.OperatedClientConnection.isOpen, java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis и другие...
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.managedConn, org.apache.http.impl.conn.SingleClientConnManager.uniquePoolEntry, org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.connection, org.apache.http.impl.conn.SingleClientConnManager.lastReleaseTime, org.apache.http.impl.conn.SingleClientConnManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 62
        // Строковые константы: "Problem while shutting down ma..."
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.shutdown, org.apache.commons.logging.Log.debug и другие...
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.isShutDown, org.apache.http.impl.conn.SingleClientConnManager.uniquePoolEntry, org.apache.http.impl.conn.SingleClientConnManager.managedConn, org.apache.http.impl.conn.SingleClientConnManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void revokeConnection() {
        // Байткод инструкций: 40
        // Строковые константы: "Problem while shutting down co..."
        // Вызовы методов: org.apache.http.impl.conn.SingleClientConnManager$ConnAdapter.detach, org.apache.http.impl.conn.SingleClientConnManager$PoolEntry.shutdown, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.SingleClientConnManager.managedConn, org.apache.http.impl.conn.SingleClientConnManager.uniquePoolEntry, org.apache.http.impl.conn.SingleClientConnManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
