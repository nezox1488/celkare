package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ManagedHttpClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ManagedHttpClientConnection implements org.apache.http.HttpClientConnection, org.apache.http.HttpInetConnection {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getId();

    public abstract void bind(java.net.Socket arg0) throws java.io.IOException;

    public abstract java.net.Socket getSocket();

    public abstract javax.net.ssl.SSLSession getSSLSession();

}
