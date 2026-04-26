package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/PoolingHttpClientConnectionManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class PoolingHttpClientConnectionManager implements org.apache.http.conn.HttpClientConnectionManager, org.apache.http.pool.ConnPoolControl, java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData configData;
    private final org.apache.http.impl.conn.CPool pool;
    private final org.apache.http.impl.conn.HttpClientConnectionOperator connectionOperator;

    // ========== МЕТОДЫ ==========

    private static org.apache.http.config.Registry getDefaultRegistry() {
        // Байткод инструкций: 9
        // Строковые константы: "http", "https"
        // Вызовы методов: org.apache.http.config.RegistryBuilder.create, org.apache.http.conn.socket.PlainConnectionSocketFactory.getSocketFactory, org.apache.http.config.RegistryBuilder.register, org.apache.http.conn.ssl.SSLConnectionSocketFactory.getSocketFactory, org.apache.http.config.RegistryBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PoolingHttpClientConnectionManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.getDefaultRegistry, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.getDefaultRegistry, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(org.apache.http.config.Registry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(org.apache.http.config.Registry arg0, org.apache.http.conn.DnsResolver arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(org.apache.http.config.Registry arg0, org.apache.http.conn.HttpConnectionFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(org.apache.http.conn.HttpConnectionFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.getDefaultRegistry, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(org.apache.http.config.Registry arg0, org.apache.http.conn.HttpConnectionFactory arg1, org.apache.http.conn.DnsResolver arg2) {
        // Байткод инструкций: 9
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolingHttpClientConnectionManager(org.apache.http.config.Registry arg0, org.apache.http.conn.HttpConnectionFactory arg1, org.apache.http.conn.SchemePortResolver arg2, org.apache.http.conn.DnsResolver arg3, long arg4, java.util.concurrent.TimeUnit arg5) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.<init>, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$InternalConnectionFactory.<init>
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.connectionOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PoolingHttpClientConnectionManager(org.apache.http.impl.conn.CPool arg0, org.apache.http.config.Lookup arg1, org.apache.http.conn.SchemePortResolver arg2, org.apache.http.conn.DnsResolver arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.<init>, org.apache.http.impl.conn.HttpClientConnectionOperator.<init>
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.connectionOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.shutdown, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.impl.conn.CPool.getTotalStats, org.apache.http.impl.conn.CPool.getStats, java.lang.StringBuilder.append, org.apache.http.pool.PoolStats.getAvailable и другие...
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(org.apache.http.impl.conn.CPoolEntry arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "[id: ", "]", "[route: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.CPoolEntry.getId, org.apache.http.impl.conn.CPoolEntry.getRoute, org.apache.http.impl.conn.CPoolEntry.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "HTTP route", "Connection request: "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.format
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpClientConnection leaseConnection(java.util.concurrent.Future arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, org.apache.http.conn.ConnectionPoolTimeoutException {
        // Байткод инструкций: 63
        // Строковые константы: "Pool entry with no connection", "Connection leased: ", "Timeout waiting for connection..."
        // Вызовы методов: java.util.concurrent.Future.get, java.util.concurrent.Future.isCancelled, java.lang.InterruptedException.<init>, org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.util.Asserts.check и другие...
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseConnection(org.apache.http.HttpClientConnection arg0, java.lang.Object arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 182
        // Строковые константы: "Managed connection", "for ", " seconds" и еще 5
        // Числовые константы: 1000.0
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.CPoolProxy.detach, org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.conn.ManagedHttpClientConnection.isOpen, org.apache.http.impl.conn.CPoolEntry.setState и другие...
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, int arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException {
        // Байткод инструкций: 74
        // Строковые константы: "Managed Connection", "HTTP route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.CPoolProxy.getPoolEntry, org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.conn.routing.HttpRoute.getTargetHost и другие...
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData, org.apache.http.config.SocketConfig.DEFAULT, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.connectionOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void upgrade(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 40
        // Строковые константы: "Managed Connection", "HTTP route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.CPoolProxy.getPoolEntry, org.apache.http.impl.conn.CPoolEntry.getConnection, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.impl.conn.HttpClientConnectionOperator.upgrade
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.connectionOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void routeComplete(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "Managed Connection", "HTTP route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.CPoolProxy.getPoolEntry, org.apache.http.impl.conn.CPoolEntry.markRouteComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 23
        // Строковые константы: "Connection manager is shutting...", "I/O exception shutting down co...", "Connection manager shut down"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.conn.CPool.shutdown
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Closing connections idle longe...", " "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 8
        // Строковые константы: "Closing expired connections"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.conn.CPool.closeExpired
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.log, org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxTotal() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.CPool.getMaxTotal
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxTotal(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.CPool.setMaxTotal
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultMaxPerRoute() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.CPool.getDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDefaultMaxPerRoute(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.CPool.setDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxPerRoute(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.CPool.getMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxPerRoute(org.apache.http.conn.routing.HttpRoute arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.CPool.setMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.pool.PoolStats getTotalStats() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.CPool.getTotalStats
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.pool.PoolStats getStats(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.CPool.getStats
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.config.SocketConfig getDefaultSocketConfig() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.getDefaultSocketConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultSocketConfig(org.apache.http.config.SocketConfig arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.setDefaultSocketConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.ConnectionConfig getDefaultConnectionConfig() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.getDefaultConnectionConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultConnectionConfig(org.apache.http.config.ConnectionConfig arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.setDefaultConnectionConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.SocketConfig getSocketConfig(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.getSocketConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSocketConfig(org.apache.http.HttpHost arg0, org.apache.http.config.SocketConfig arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.setSocketConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.ConnectionConfig getConnectionConfig(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.getConnectionConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConnectionConfig(org.apache.http.HttpHost arg0, org.apache.http.config.ConnectionConfig arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.setConnectionConfig
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.configData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.pool.PoolStats getStats(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.getStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxPerRoute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.getMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxPerRoute(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.setMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
