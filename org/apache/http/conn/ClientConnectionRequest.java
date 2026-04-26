package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ClientConnectionRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ClientConnectionRequest {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.conn.ManagedClientConnection getConnection(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, org.apache.http.conn.ConnectionPoolTimeoutException;

    public abstract void abortRequest();

}
