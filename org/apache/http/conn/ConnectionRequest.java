package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ConnectionRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionRequest implements org.apache.http.concurrent.Cancellable {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpClientConnection get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, org.apache.http.conn.ConnectionPoolTimeoutException;

}
