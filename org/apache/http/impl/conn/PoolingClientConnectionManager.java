package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/PoolingClientConnectionManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class PoolingClientConnectionManager implements org.apache.http.conn.ClientConnectionManager, org.apache.http.pool.ConnPoolControl {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;
    private final org.apache.http.impl.conn.HttpConnPool pool;
    private final org.apache.http.conn.ClientConnectionOperator operator;
    private final org.apache.http.conn.DnsResolver dnsResolver;

    // ========== МЕТОДЫ ==========

    public PoolingClientConnectionManager(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 6
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.impl.conn.PoolingClientConnectionManager.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingClientConnectionManager(org.apache.http.conn.scheme.SchemeRegistry arg0, org.apache.http.conn.DnsResolver arg1) {
        // Байткод инструкций: 7
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.impl.conn.PoolingClientConnectionManager.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingClientConnectionManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.SchemeRegistryFactory.createDefault, org.apache.http.impl.conn.PoolingClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingClientConnectionManager(org.apache.http.conn.scheme.SchemeRegistry arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.SystemDefaultDnsResolver.<init>, org.apache.http.impl.conn.PoolingClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingClientConnectionManager(org.apache.http.conn.scheme.SchemeRegistry arg0, long arg1, java.util.concurrent.TimeUnit arg2, org.apache.http.conn.DnsResolver arg3) {
        // Байткод инструкций: 40
        // Строковые константы: "Scheme registry", "DNS resolver"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.PoolingClientConnectionManager.createConnectionOperator
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, org.apache.http.impl.conn.PoolingClientConnectionManager.schemeRegistry, org.apache.http.impl.conn.PoolingClientConnectionManager.dnsResolver, org.apache.http.impl.conn.PoolingClientConnectionManager.operator, org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.PoolingClientConnectionManager.shutdown, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.conn.ClientConnectionOperator createConnectionOperator(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.DefaultClientConnectionOperator.<init>
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.dnsResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "[route: ", "]", "[state: " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatStats(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "[total kept alive: ", "; ", "route allocated: " и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.impl.conn.HttpConnPool.getTotalStats, org.apache.http.impl.conn.HttpConnPool.getStats, java.lang.StringBuilder.append, org.apache.http.pool.PoolStats.getAvailable и другие...
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(org.apache.http.impl.conn.HttpPoolEntry arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "[id: ", "]", "[route: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.HttpPoolEntry.getId, org.apache.http.impl.conn.HttpPoolEntry.getRoute, org.apache.http.impl.conn.HttpPoolEntry.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ClientConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "HTTP route", "Connection request: "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.PoolingClientConnectionManager.format
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.conn.ManagedClientConnection leaseConnection(java.util.concurrent.Future arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, org.apache.http.conn.ConnectionPoolTimeoutException {
        // Байткод инструкций: 87
        // Строковые константы: "Pool entry with no connection", "Connection leased: ", "Unexpected exception leasing c..." и еще 1
        // Вызовы методов: java.util.concurrent.Future.get, java.util.concurrent.Future.isCancelled, java.lang.InterruptedException.<init>, org.apache.http.impl.conn.HttpPoolEntry.getConnection, org.apache.http.util.Asserts.check и другие...
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, org.apache.http.impl.conn.PoolingClientConnectionManager.operator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseConnection(org.apache.http.conn.ManagedClientConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 169
        // Строковые константы: "Connection class mismatch, con...", "Connection not obtained from t...", "I/O exception shutting down re..." и еще 6
        // Вызовы методов: org.apache.http.util.Args.check, org.apache.http.impl.conn.ManagedClientConnectionImpl.getManager, org.apache.http.util.Asserts.check, org.apache.http.impl.conn.ManagedClientConnectionImpl.detach, org.apache.http.impl.conn.ManagedClientConnectionImpl.isOpen и другие...
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 23
        // Строковые константы: "Connection manager is shutting...", "I/O exception shutting down co...", "Connection manager shut down"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.conn.HttpConnPool.shutdown
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Closing connections idle longe...", " "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 8
        // Строковые константы: "Closing expired connections"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.conn.HttpConnPool.closeExpired
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.log, org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxTotal() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.getMaxTotal
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxTotal(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.setMaxTotal
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultMaxPerRoute() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.getDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDefaultMaxPerRoute(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.setDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxPerRoute(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.getMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxPerRoute(org.apache.http.conn.routing.HttpRoute arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.setMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.pool.PoolStats getTotalStats() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.getTotalStats
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.pool.PoolStats getStats(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.getStats
        // Доступ к полям: org.apache.http.impl.conn.PoolingClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.pool.PoolStats getStats(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingClientConnectionManager.getStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxPerRoute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingClientConnectionManager.getMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxPerRoute(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingClientConnectionManager.setMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
