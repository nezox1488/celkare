package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/ManagedClientConnectionImpl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ManagedClientConnectionImpl implements org.apache.http.conn.ManagedClientConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.ClientConnectionManager manager;
    private final org.apache.http.conn.ClientConnectionOperator operator;
    private volatile org.apache.http.impl.conn.HttpPoolEntry poolEntry;
    private volatile boolean reusable;
    private volatile long duration;

    // ========== МЕТОДЫ ==========

    ManagedClientConnectionImpl(org.apache.http.conn.ClientConnectionManager arg0, org.apache.http.conn.ClientConnectionOperator arg1, org.apache.http.impl.conn.HttpPoolEntry arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "Connection manager", "Connection operator", "HTTP pool entry"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.manager, org.apache.http.impl.conn.ManagedClientConnectionImpl.operator, org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry, org.apache.http.impl.conn.ManagedClientConnectionImpl.reusable, org.apache.http.impl.conn.ManagedClientConnectionImpl.duration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getId() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.conn.HttpPoolEntry getPoolEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.conn.HttpPoolEntry detach() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ClientConnectionManager getManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.conn.OperatedClientConnection getConnection() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getConnection
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.conn.OperatedClientConnection ensureConnection() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.conn.ConnectionShutdownException.<init>, org.apache.http.impl.conn.HttpPoolEntry.getConnection
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.impl.conn.HttpPoolEntry ensurePoolEntry() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.ConnectionShutdownException.<init>
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getConnection, org.apache.http.impl.conn.HttpPoolEntry.getTracker, org.apache.http.conn.routing.RouteTracker.reset, org.apache.http.conn.OperatedClientConnection.close
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getConnection, org.apache.http.impl.conn.HttpPoolEntry.getTracker, org.apache.http.conn.routing.RouteTracker.reset, org.apache.http.conn.OperatedClientConnection.shutdown
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.getConnection, org.apache.http.conn.OperatedClientConnection.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStale() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.getConnection, org.apache.http.conn.OperatedClientConnection.isStale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSocketTimeout(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.setSocketTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSocketTimeout() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getSocketTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.HttpConnectionMetrics getMetrics() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isResponseAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.isResponseAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void receiveResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.receiveResponseEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse receiveResponseHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.receiveResponseHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.sendRequestEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendRequestHeader(org.apache.http.HttpRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.sendRequestHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getLocalAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLocalPort() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getLocalPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.InetAddress getRemoteAddress() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getRemoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRemotePort() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getRemotePort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSecure() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.isSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void bind(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket getSocket() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSession getSSLSession() {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.conn.OperatedClientConnection.getSocket, javax.net.ssl.SSLSocket.getSession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.protocol.HttpContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.protocol.HttpContext.removeAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensureConnection, org.apache.http.protocol.HttpContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.routing.HttpRoute getRoute() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensurePoolEntry, org.apache.http.impl.conn.HttpPoolEntry.getEffectiveRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void open(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 118
        // Строковые константы: "Route", "HTTP parameters", "Route tracker" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.ConnectionShutdownException.<init>, org.apache.http.impl.conn.HttpPoolEntry.getTracker, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected и другие...
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry, org.apache.http.impl.conn.ManagedClientConnectionImpl.operator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tunnelTarget(boolean arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 97
        // Строковые константы: "HTTP parameters", "Route tracker", "Connection not open" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.ConnectionShutdownException.<init>, org.apache.http.impl.conn.HttpPoolEntry.getTracker, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected и другие...
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tunnelProxy(org.apache.http.HttpHost arg0, boolean arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 89
        // Строковые константы: "Next proxy", "HTTP parameters", "Route tracker" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.ConnectionShutdownException.<init>, org.apache.http.impl.conn.HttpPoolEntry.getTracker, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected и другие...
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void layerProtocol(org.apache.http.protocol.HttpContext arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 103
        // Строковые константы: "HTTP parameters", "Route tracker", "Connection not open" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.ConnectionShutdownException.<init>, org.apache.http.impl.conn.HttpPoolEntry.getTracker, org.apache.http.util.Asserts.notNull, org.apache.http.conn.routing.RouteTracker.isConnected и другие...
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry, org.apache.http.impl.conn.ManagedClientConnectionImpl.operator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getState() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensurePoolEntry, org.apache.http.impl.conn.HttpPoolEntry.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.ManagedClientConnectionImpl.ensurePoolEntry, org.apache.http.impl.conn.HttpPoolEntry.setState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void markReusable() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unmarkReusable() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMarkedReusable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIdleDuration(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 16
        // Числовые константы: -1
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.duration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection() {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.http.conn.ClientConnectionManager.releaseConnection
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry, org.apache.http.impl.conn.ManagedClientConnectionImpl.manager, org.apache.http.impl.conn.ManagedClientConnectionImpl.duration, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abortConnection() {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.http.impl.conn.HttpPoolEntry.getConnection, org.apache.http.conn.OperatedClientConnection.shutdown, org.apache.http.conn.ClientConnectionManager.releaseConnection и другие...
        // Доступ к полям: org.apache.http.impl.conn.ManagedClientConnectionImpl.poolEntry, org.apache.http.impl.conn.ManagedClientConnectionImpl.reusable, org.apache.http.impl.conn.ManagedClientConnectionImpl.manager, org.apache.http.impl.conn.ManagedClientConnectionImpl.duration, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
