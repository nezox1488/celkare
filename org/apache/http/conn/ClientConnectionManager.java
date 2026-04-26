package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ClientConnectionManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ClientConnectionManager {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry();

    public abstract org.apache.http.conn.ClientConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1);

    public abstract void releaseConnection(org.apache.http.conn.ManagedClientConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2);

    public abstract void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1);

    public abstract void closeExpiredConnections();

    public abstract void shutdown();

}
