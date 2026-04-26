package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/HttpClientConnectionManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpClientConnectionManager {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.conn.ConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1);

    public abstract void releaseConnection(org.apache.http.HttpClientConnection arg0, java.lang.Object arg1, long arg2, java.util.concurrent.TimeUnit arg3);

    public abstract void connect(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, int arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException;

    public abstract void upgrade(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException;

    public abstract void routeComplete(org.apache.http.HttpClientConnection arg0, org.apache.http.conn.routing.HttpRoute arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException;

    public abstract void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1);

    public abstract void closeExpiredConnections();

    public abstract void shutdown();

}
