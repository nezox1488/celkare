package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/OperatedClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface OperatedClientConnection implements org.apache.http.HttpClientConnection, org.apache.http.HttpInetConnection {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpHost getTargetHost();

    public abstract boolean isSecure();

    public abstract java.net.Socket getSocket();

    public abstract void opening(java.net.Socket arg0, org.apache.http.HttpHost arg1) throws java.io.IOException;

    public abstract void openCompleted(boolean arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException;

    public abstract void update(java.net.Socket arg0, org.apache.http.HttpHost arg1, boolean arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException;

}
