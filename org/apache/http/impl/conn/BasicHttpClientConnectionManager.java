package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/BasicHttpClientConnectionManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpClientConnectionManager implements org.apache.http.conn.HttpClientConnectionManager, java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.conn.HttpClientConnectionOperator connectionOperator;
    private final org.apache.http.conn.HttpConnectionFactory connFactory;
    private org.apache.http.conn.ManagedHttpClientConnection conn;
    private org.apache.http.conn.routing.HttpRoute route;
    private java.lang.Object state;
    private long updated;
    private long expiry;
    private boolean leased;
    private org.apache.http.config.SocketConfig socketConfig;
    private org.apache.http.config.ConnectionConfig connConfig;
    private volatile boolean shutdown;

    // ========== МЕТОДЫ ==========

    private static org.apache.http.config.Registry getDefaultRegistry() {
        // Байткод инструкций: 9
        // Строковые константы: "http", "https"
        // Вызовы методов: org.apache.http.config.RegistryBuilder.create, org.apache.http.conn.socket.PlainConnectionSocketFactory.getSocketFactory, org.apache.http.config.RegistryBuilder.register, org.apache.http.conn.ssl.SSLConnectionSocketFactory.getSocketFactory, org.apache.http.config.RegistryBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BasicHttpClientConnectionManager(org.apache.http.config.Lookup arg0, org.apache.http.conn.HttpConnectionFactory arg1, org.apache.http.conn.SchemePortResolver arg2, org.apache.http.conn.DnsResolver arg3) {
        // Байткод инструкций: 34
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.conn.HttpClientConnectionOperator.<init>
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.log, org.apache.http.impl.conn.BasicHttpClientConnectionManager.connectionOperator, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.INSTANCE, org.apache.http.impl.conn.BasicHttpClientConnectionManager.connFactory, org.apache.http.impl.conn.BasicHttpClientConnectionManager.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpClientConnectionManager(org.apache.http.config.Lookup arg0, org.apache.http.conn.HttpConnectionFactory arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpClientConnectionManager(org.apache.http.config.Lookup arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpClientConnectionManager() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.getDefaultRegistry, org.apache.http.impl.conn.BasicHttpClientConnectionManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.http.conn.routing.HttpRoute getRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getState() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized org.apache.http.config.SocketConfig getSocketConfig() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.socketConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setSocketConfig(org.apache.http.config.SocketConfig arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.config.SocketConfig.DEFAULT, org.apache.http.impl.conn.BasicHttpClientConnectionManager.socketConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized org.apache.http.config.ConnectionConfig getConnectionConfig() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.connConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setConnectionConfig(org.apache.http.config.ConnectionConfig arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.config.ConnectionConfig.DEFAULT, org.apache.http.impl.conn.BasicHttpClientConnectionManager.connConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.conn.ConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "Route"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.BasicHttpClientConnectionManager$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void closeConnection() {
        // Байткод инструкций: 30
        // Строковые константы: "Closing connection", "I/O exception closing connecti..."
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.conn.ManagedHttpClientConnection.close, org.apache.commons.logging.Log.isDebugEnabled
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.conn, org.apache.http.impl.conn.BasicHttpClientConnectionManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownConnection() {
        // Байткод инструкций: 30
        // Строковые константы: "Shutting down connection", "I/O exception shutting down co..."
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.conn.ManagedHttpClientConnection.shutdown, org.apache.commons.logging.Log.isDebugEnabled
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.conn, org.apache.http.impl.conn.BasicHttpClientConnectionManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkExpiry() {
        // Байткод инструкций: 32
        // Строковые константы: "Connection expired @ "
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Date.<init>
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.conn, org.apache.http.impl.conn.BasicHttpClientConnectionManager.expiry, org.apache.http.impl.conn.BasicHttpClientConnectionManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized org.apache.http.HttpClientConnection getConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "Connection manager has been sh...", "Get connection for route ", "Connection is still allocated"
        // Вызовы методов: org.apache.http.util.Asserts.check, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown, org.apache.http.impl.conn.BasicHttpClientConnectionManager.log, org.apache.http.impl.conn.BasicHttpClientConnectionManager.leased, org.apache.http.impl.conn.BasicHttpClientConnectionManager.route, org.apache.http.impl.conn.BasicHttpClientConnectionManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void releaseConnection(org.apache.http.HttpClientConnection arg0, java.lang.Object arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 132
        // Строковые константы: "Connection", "Connection not obtained from t...", "Releasing connection " и еще 4
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.conn, org.apache.http.impl.conn.BasicHttpClientConnectionManager.log, org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown, org.apache.http.impl.conn.BasicHttpClientConnectionManager.updated, org.apache.http.impl.conn.BasicHttpClientConnectionManager.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, int arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException {
        // Байткод инструкций: 46
        // Строковые константы: "Connection", "HTTP route", "Connection not obtained from t..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check, org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.conn.routing.HttpRoute.getLocalSocketAddress
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.conn, org.apache.http.impl.conn.BasicHttpClientConnectionManager.connectionOperator, org.apache.http.impl.conn.BasicHttpClientConnectionManager.socketConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void upgrade(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "Connection", "HTTP route", "Connection not obtained from t..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.impl.conn.HttpClientConnectionOperator.upgrade
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.conn, org.apache.http.impl.conn.BasicHttpClientConnectionManager.connectionOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void routeComplete(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void closeExpiredConnections() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.checkExpiry
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown, org.apache.http.impl.conn.BasicHttpClientConnectionManager.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Time unit"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.TimeUnit.toMillis, java.lang.System.currentTimeMillis, org.apache.http.impl.conn.BasicHttpClientConnectionManager.closeConnection
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown, org.apache.http.impl.conn.BasicHttpClientConnectionManager.leased, org.apache.http.impl.conn.BasicHttpClientConnectionManager.updated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void shutdown() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdownConnection
        // Доступ к полям: org.apache.http.impl.conn.BasicHttpClientConnectionManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
