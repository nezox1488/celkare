package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/HttpRoutedConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRoutedConnection implements org.apache.http.HttpInetConnection {

    // ========== МЕТОДЫ ==========

    public abstract boolean isSecure();

    public abstract org.apache.http.conn.routing.HttpRoute getRoute();

    public abstract javax.net.ssl.SSLSession getSSLSession();

}
